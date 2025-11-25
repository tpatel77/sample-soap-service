package com.example.demo.client;

import com.example.demo.exception.SoapProcessingException;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.ws.client.WebServiceClientException;
import org.springframework.ws.client.WebServiceIOException;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.client.SoapFaultClientException;

import com.example.demo.model.Message;

import java.io.StringReader;
import java.io.StringWriter;

/**
 * Enhanced SOAP client with comprehensive error handling
 */
@Component
public class EnhancedSoapClient {

    private static final Logger logger = LoggerFactory.getLogger(EnhancedSoapClient.class);
    private final WebServiceTemplate webServiceTemplate;
    private final JAXBContext jaxbContext;

    public EnhancedSoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
        try {
            this.jaxbContext = JAXBContext.newInstance(Message.class);
        } catch (JAXBException e) {
            logger.error("Failed to initialize JAXB context", e);
            throw new RuntimeException("Failed to initialize JAXB context", e);
        }
    }

    /**
     * Send SOAP request with comprehensive error handling
     * 
     * @param serviceUrl Target SOAP service URL
     * @param requestXml XML request string
     * @return Response XML string
     */
    public String sendSoapRequest(String serviceUrl, String requestXml) {
        if (serviceUrl == null || serviceUrl.trim().isEmpty()) {
            throw new SoapProcessingException("Service URL cannot be null or empty", "INVALID_CONFIG");
        }

        if (requestXml == null || requestXml.trim().isEmpty()) {
            throw new SoapProcessingException("Request XML cannot be null or empty", "INVALID_REQUEST");
        }

        logger.info("Sending SOAP request to: {}", serviceUrl);
        logger.debug("Request XML size: {} bytes", requestXml.length());

        try {
            // Unmarshal request
            Message requestMessage = unmarshalXml(requestXml);

            // Send request and get response
            Message responseMessage = (Message) webServiceTemplate.marshalSendAndReceive(
                    serviceUrl,
                    requestMessage);

            // Marshal response
            String responseXml = marshalXml(responseMessage);

            logger.info("Successfully received SOAP response. Size: {} bytes", responseXml.length());
            return responseXml;

        } catch (SoapFaultClientException e) {
            logger.error("SOAP fault occurred: {}", e.getFaultStringOrReason(), e);
            throw new SoapProcessingException(
                    "SOAP fault: " + e.getFaultStringOrReason(),
                    "SOAP_FAULT",
                    e);

        } catch (WebServiceIOException e) {
            logger.error("Network/IO error calling SOAP service: {}", e.getMessage(), e);
            throw new SoapProcessingException(
                    "Unable to connect to SOAP service at " + serviceUrl,
                    "SERVICE_UNAVAILABLE",
                    e);

        } catch (WebServiceClientException e) {
            logger.error("Web service client error: {}", e.getMessage(), e);
            throw new SoapProcessingException(
                    "Error communicating with SOAP service: " + e.getMessage(),
                    "CLIENT_ERROR",
                    e);

        } catch (SoapProcessingException e) {
            // Re-throw our own exceptions
            throw e;

        } catch (Exception e) {
            logger.error("Unexpected error sending SOAP request", e);
            throw new SoapProcessingException(
                    "Unexpected error calling SOAP service",
                    "UNKNOWN_ERROR",
                    e);
        }
    }

    private Message unmarshalXml(String xml) {
        try {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            return (Message) unmarshaller.unmarshal(new StringReader(xml));
        } catch (JAXBException e) {
            throw new SoapProcessingException("Failed to parse request XML", "UNMARSHAL_ERROR", e);
        }
    }

    private String marshalXml(Message message) {
        try {
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
            StringWriter writer = new StringWriter();
            marshaller.marshal(message, writer);
            return writer.toString();
        } catch (JAXBException e) {
            throw new SoapProcessingException("Failed to create response XML", "MARSHAL_ERROR", e);
        }
    }
}
