package com.example.demo.controller;

import com.example.demo.client.EnhancedSoapClient;
import com.example.demo.dto.AcknowledgmentResult;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PAInitiationRequestDTO;
import com.example.demo.exception.SoapProcessingException;
import com.example.demo.model.Message;
import com.example.demo.service.PARequestMappingService;
import com.example.demo.service.SoapMarshallingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Production-grade controller for PA Initiation requests
 * Accepts JSON, converts to SOAP, sends to external service, handles
 * acknowledgment
 */
@RestController
@RequestMapping("/api/pa-initiation")
public class PAInitiationController {

    private static final Logger logger = LoggerFactory.getLogger(PAInitiationController.class);

    private final PARequestMappingService mappingService;
    private final SoapMarshallingService marshallingService;
    private final EnhancedSoapClient soapClient;

    @Value("${soap.service.url:http://localhost:8888/mockService}")
    private String soapServiceUrl;

    @Autowired
    public PAInitiationController(
            PARequestMappingService mappingService,
            SoapMarshallingService marshallingService,
            EnhancedSoapClient soapClient) {
        this.mappingService = mappingService;
        this.marshallingService = marshallingService;
        this.soapClient = soapClient;
    }

    /**
     * Submit PA Initiation Request
     * 
     * @param requestDTO JSON request DTO
     * @return Acknowledgment result
     */
    @PostMapping(value = "/submit", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<AcknowledgmentResult>> submitPARequest(
            @RequestBody PAInitiationRequestDTO requestDTO) {

        logger.info("Received PA initiation request. PA Reference ID: {}", requestDTO.getPaReferenceId());

        try {
            // Step 1: Validate required fields
            validateRequest(requestDTO);

            // Step 2: Map JSON DTO to SOAP POJOs
            Message requestMessage = mappingService.mapToMessage(requestDTO);
            logger.debug("Successfully mapped DTO to Message POJO");

            // Step 3: Marshal to XML
            String requestXml = marshallingService.marshalToXml(requestMessage);
            logger.debug("Successfully marshalled Message to XML");

            // Step 4: Send SOAP request
            String responseXml = soapClient.sendSoapRequest(soapServiceUrl, requestXml);
            logger.debug("Received SOAP response");

            // Step 5: Unmarshal response
            Message responseMessage = marshallingService.unmarshalFromXml(responseXml);

            // Step 6: Process acknowledgment
            AcknowledgmentResult ackResult = processAcknowledgmentResponse(responseMessage);

            logger.info("PA request submitted successfully. Status Code: {}", ackResult.getStatusCode());

            return ResponseEntity
                    .ok()
                    .body(ApiResponse.success("PA request submitted successfully", ackResult));

        } catch (SoapProcessingException e) {
            logger.error("SOAP processing error: {} (Code: {})", e.getMessage(), e.getErrorCode());
            HttpStatus status = determineHttpStatus(e.getErrorCode());
            return ResponseEntity
                    .status(status)
                    .body(ApiResponse.error(e.getMessage(), e.getErrorCode()));

        } catch (IllegalArgumentException e) {
            logger.warn("Invalid request: {}", e.getMessage());
            return ResponseEntity
                    .badRequest()
                    .body(ApiResponse.error(e.getMessage(), "INVALID_REQUEST"));

        } catch (Exception e) {
            logger.error("Unexpected error processing PA request", e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Internal server error occurred", "INTERNAL_ERROR"));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("PA Initiation service is healthy", "OK"));
    }

    /**
     * Validate required fields in request
     */
    private void validateRequest(PAInitiationRequestDTO dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Request body cannot be null");
        }

        if (dto.getPaReferenceId() == null || dto.getPaReferenceId().trim().isEmpty()) {
            throw new IllegalArgumentException("PA Reference ID is required");
        }

        if (dto.getPatient() == null) {
            throw new IllegalArgumentException("Patient information is required");
        }

        if (dto.getPrescriber() == null) {
            throw new IllegalArgumentException("Prescriber information is required");
        }

        if (dto.getMedication() == null) {
            throw new IllegalArgumentException("Medication information is required");
        }
    }

    /**
     * Process acknowledgment response
     */
    private AcknowledgmentResult processAcknowledgmentResponse(Message response) {
        if (response == null || response.getBody() == null) {
            throw new SoapProcessingException("Invalid acknowledgment response", "ACK_ERROR");
        }

        if (response.getBody().getStatus() == null) {
            throw new SoapProcessingException("Status not found in acknowledgment", "ACK_ERROR");
        }

        String statusCode = response.getBody().getStatus().getCode();

        // Status code 010 indicates success
        if (!"010".equals(statusCode)) {
            logger.warn("Received non-success status code: {}", statusCode);
        }

        return AcknowledgmentResult.success(
                statusCode,
                response.getHeader() != null ? response.getHeader().getMessageID() : null,
                null, // RelatesToMessageID not available in response header
                response.getHeader() != null ? response.getHeader().getSentTime() : null);
    }

    /**
     * Determine appropriate HTTP status code based on error code
     */
    private HttpStatus determineHttpStatus(String errorCode) {
        if (errorCode == null) {
            return HttpStatus.INTERNAL_SERVER_ERROR;
        }

        switch (errorCode) {
            case "INVALID_INPUT":
            case "INVALID_REQUEST":
            case "MISSING_FIELDS":
                return HttpStatus.BAD_REQUEST;

            case "MAPPING_ERROR":
            case "SOAP_FAULT":
            case "ACK_ERROR":
                return HttpStatus.UNPROCESSABLE_ENTITY;

            case "SERVICE_UNAVAILABLE":
            case "CLIENT_ERROR":
                return HttpStatus.SERVICE_UNAVAILABLE;

            case "MARSHAL_ERROR":
            case "UNMARSHAL_ERROR":
            default:
                return HttpStatus.INTERNAL_SERVER_ERROR;
        }
    }

    /**
     * Global exception handler
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException e) {
        logger.warn("Invalid argument: {}", e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(e.getMessage(), "INVALID_ARGUMENT"));
    }
}
