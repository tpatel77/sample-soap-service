package com.example.demo.service;

import com.example.demo.dto.PAResponseResult;
import com.example.demo.exception.SoapProcessingException;
import com.example.demo.model.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.StringReader;

/**
 * Service for processing PAInitiationResponse SOAP messages
 */
@Service
public class PAResponseProcessingService {

    private static final Logger logger = LoggerFactory.getLogger(PAResponseProcessingService.class);
    private final JAXBContext jaxbContext;

    public PAResponseProcessingService() {
        try {
            this.jaxbContext = JAXBContext.newInstance(Message.class);
        } catch (JAXBException e) {
            logger.error("Failed to initialize JAXB context", e);
            throw new RuntimeException("Failed to initialize JAXB context", e);
        }
    }

    /**
     * Process raw SOAP XML and extract PAInitiationResponse information
     * 
     * @param soapXml Raw SOAP XML string
     * @return PAResponseResult containing processed information
     * @throws SoapProcessingException if processing fails
     */
    public PAResponseResult processPAResponse(String soapXml) {
        if (soapXml == null || soapXml.trim().isEmpty()) {
            throw new SoapProcessingException("SOAP XML cannot be null or empty", "INVALID_INPUT");
        }

        try {
            logger.info("Starting to process PAInitiationResponse SOAP message");

            // Unmarshal XML to Message object
            Message message = unmarshalSoapMessage(soapXml);

            // Validate message structure
            validateMessage(message);

            // Extract PAInitiationResponse
            PAInitiationResponse response = message.getBody().getPAInitiationResponse();
            if (response == null) {
                throw new SoapProcessingException("PAInitiationResponse not found in message body", "MISSING_RESPONSE");
            }

            // Determine response type and build result
            PAResponseResult result = buildResponseResult(response);

            logger.info("Successfully processed PAInitiationResponse. Type: {}, PA Reference ID: {}",
                    result.getResponseType(), result.getPaReferenceId());

            return result;

        } catch (SoapProcessingException e) {
            logger.error("SOAP processing error: {}", e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            logger.error("Unexpected error processing SOAP message", e);
            throw new SoapProcessingException("Unexpected error processing SOAP message", "PROCESSING_ERROR", e);
        }
    }

    /**
     * Unmarshal SOAP XML to Message object
     */
    private Message unmarshalSoapMessage(String soapXml) {
        try {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            StringReader reader = new StringReader(soapXml);
            return (Message) unmarshaller.unmarshal(reader);
        } catch (JAXBException e) {
            logger.error("Failed to unmarshal SOAP XML", e);
            throw new SoapProcessingException("Failed to parse SOAP XML. Invalid XML structure.", "UNMARSHAL_ERROR", e);
        }
    }

    /**
     * Validate message structure
     */
    private void validateMessage(Message message) {
        if (message == null) {
            throw new SoapProcessingException("Message is null after unmarshalling", "INVALID_MESSAGE");
        }

        if (message.getBody() == null) {
            throw new SoapProcessingException("Message body is missing", "MISSING_BODY");
        }

        if (message.getHeader() == null) {
            logger.warn("Message header is missing");
        }
    }

    /**
     * Build PAResponseResult from PAInitiationResponse
     */
    private PAResponseResult buildResponseResult(PAInitiationResponse response) {
        PAResponseResult.Builder builder = PAResponseResult.builder()
                .paReferenceId(response.getPAReferenceID())
                .paPriorityIndicator(response.getPAPriorityIndicator());

        // Extract patient information
        if (response.getPatient() != null && response.getPatient().getHumanPatient() != null) {
            HumanPatient patient = response.getPatient().getHumanPatient();
            if (patient.getName() != null) {
                String patientName = patient.getName().getFirstName() + " " + patient.getName().getLastName();
                builder.patientName(patientName);
            }
        }

        // Extract prescriber information
        if (response.getPrescriber() != null && response.getPrescriber().getNonVeterinarian() != null) {
            NonVeterinarian prescriber = response.getPrescriber().getNonVeterinarian();
            if (prescriber.getName() != null) {
                String prescriberName = prescriber.getName().getFirstName() + " " + prescriber.getName().getLastName();
                builder.prescriberName(prescriberName);
            }
        }

        // Extract medication information
        if (response.getMedicationPrescribed() != null) {
            builder.medicationDescription(response.getMedicationPrescribed().getDrugDescription());
        }

        // Determine response type and extract type-specific information
        if (response.getResponse() == null || response.getResponse().getResponseStatus() == null) {
            throw new SoapProcessingException("Response status is missing", "MISSING_STATUS");
        }

        ResponseStatus status = response.getResponse().getResponseStatus();

        if (status.getOpen() != null) {
            processOpenResponse(status.getOpen(), builder);
        } else if (status.getClosed() != null) {
            processClosedResponse(status.getClosed(), builder);
        } else {
            throw new SoapProcessingException("Response status must be either Open or Closed", "INVALID_STATUS");
        }

        return builder.build();
    }

    /**
     * Process Open response type
     */
    private void processOpenResponse(Open open, PAResponseResult.Builder builder) {
        logger.info("Processing OPEN PA response");

        builder.responseType("OPEN")
                .paCaseId(open.getPACaseID())
                .paNote(open.getPANote());

        // Count questions if question set exists
        if (open.getQuestionSet() != null && open.getQuestionSet().getQuestion() != null) {
            int questionCount = open.getQuestionSet().getQuestion().size();
            builder.questionCount(questionCount);
            logger.debug("Found {} questions in question set", questionCount);
        } else {
            builder.questionCount(0);
        }
    }

    /**
     * Process Closed response type
     */
    private void processClosedResponse(Closed closed, PAResponseResult.Builder builder) {
        logger.info("Processing CLOSED PA response");

        builder.responseType("CLOSED")
                .reasonCode(closed.getReasonCode())
                .paNote(closed.getPANote());
    }
}
