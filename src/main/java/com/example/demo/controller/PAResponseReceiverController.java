package com.example.demo.controller;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.PAResponseResult;
import com.example.demo.exception.SoapProcessingException;
import com.example.demo.service.PAResponseProcessingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Production-ready REST controller for receiving and processing
 * PAInitiationResponse SOAP messages
 */
@RestController
@RequestMapping("/api/pa-response")
public class PAResponseReceiverController {

    private static final Logger logger = LoggerFactory.getLogger(PAResponseReceiverController.class);

    private final PAResponseProcessingService processingService;

    @Autowired
    public PAResponseReceiverController(PAResponseProcessingService processingService) {
        this.processingService = processingService;
    }

    /**
     * Endpoint to receive PAInitiationResponse SOAP XML
     * 
     * @param soapXml Raw SOAP XML payload
     * @return ApiResponse containing processing result or error
     */
    @PostMapping(value = "/receive", consumes = { MediaType.APPLICATION_XML_VALUE,
            MediaType.TEXT_XML_VALUE }, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<PAResponseResult>> receivePAResponse(@RequestBody String soapXml) {

        logger.info("Received PAInitiationResponse SOAP message. Size: {} bytes",
                soapXml != null ? soapXml.length() : 0);

        try {
            // Validate input
            if (soapXml == null || soapXml.trim().isEmpty()) {
                logger.warn("Received empty or null SOAP XML");
                return ResponseEntity
                        .badRequest()
                        .body(ApiResponse.error("SOAP XML payload cannot be empty", "EMPTY_PAYLOAD"));
            }

            // Process the SOAP message
            PAResponseResult result = processingService.processPAResponse(soapXml);

            // Build success response with appropriate message
            String successMessage = buildSuccessMessage(result);

            logger.info("Successfully processed PA response. Type: {}, Reference ID: {}",
                    result.getResponseType(), result.getPaReferenceId());

            return ResponseEntity
                    .ok()
                    .body(ApiResponse.success(successMessage, result));

        } catch (SoapProcessingException e) {
            logger.error("SOAP processing error: {} (Error Code: {})", e.getMessage(), e.getErrorCode());
            return ResponseEntity
                    .status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body(ApiResponse.error(e.getMessage(), e.getErrorCode()));

        } catch (Exception e) {
            logger.error("Unexpected error processing PA response", e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Internal server error occurred while processing request",
                            "INTERNAL_ERROR"));
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(ApiResponse.success("PA Response Receiver is healthy", "OK"));
    }

    /**
     * Build appropriate success message based on response type
     */
    private String buildSuccessMessage(PAResponseResult result) {
        if ("OPEN".equals(result.getResponseType())) {
            return String.format("PA request is OPEN. Case ID: %s. %d questions to answer.",
                    result.getPaCaseId(),
                    result.getQuestionCount() != null ? result.getQuestionCount() : 0);
        } else if ("CLOSED".equals(result.getResponseType())) {
            return String.format("PA request is CLOSED. Reason: %s", result.getReasonCode());
        } else {
            return "PA response processed successfully";
        }
    }

    /**
     * Global exception handler for this controller
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException e) {
        logger.warn("Invalid argument: {}", e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(e.getMessage(), "INVALID_ARGUMENT"));
    }
}
