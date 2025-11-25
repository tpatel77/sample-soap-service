package com.example.demo.service;

import com.example.demo.exception.SoapProcessingException;
import com.example.demo.model.Message;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.StringReader;
import java.io.StringWriter;

/**
 * Service for marshalling and unmarshalling SOAP messages
 */
@Service
public class SoapMarshallingService {

    private static final Logger logger = LoggerFactory.getLogger(SoapMarshallingService.class);
    private final JAXBContext jaxbContext;

    public SoapMarshallingService() {
        try {
            this.jaxbContext = JAXBContext.newInstance(Message.class);
        } catch (JAXBException e) {
            logger.error("Failed to initialize JAXB context", e);
            throw new RuntimeException("Failed to initialize JAXB context", e);
        }
    }

    /**
     * Marshal Message object to XML string
     */
    public String marshalToXml(Message message) {
        if (message == null) {
            throw new SoapProcessingException("Message cannot be null", "INVALID_INPUT");
        }

        try {
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.setProperty(Marshaller.JAXB_ENCODING, "UTF-8");

            StringWriter writer = new StringWriter();
            marshaller.marshal(message, writer);

            String xml = writer.toString();
            logger.debug("Successfully marshalled Message to XML. Size: {} bytes", xml.length());

            return xml;

        } catch (JAXBException e) {
            logger.error("Failed to marshal Message to XML", e);
            throw new SoapProcessingException("Failed to convert message to XML", "MARSHAL_ERROR", e);
        }
    }

    /**
     * Unmarshal XML string to Message object
     */
    public Message unmarshalFromXml(String xml) {
        if (xml == null || xml.trim().isEmpty()) {
            throw new SoapProcessingException("XML cannot be null or empty", "INVALID_INPUT");
        }

        try {
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            StringReader reader = new StringReader(xml);

            Message message = (Message) unmarshaller.unmarshal(reader);
            logger.debug("Successfully unmarshalled XML to Message");

            return message;

        } catch (JAXBException e) {
            logger.error("Failed to unmarshal XML to Message", e);
            throw new SoapProcessingException("Failed to parse XML response", "UNMARSHAL_ERROR", e);
        }
    }
}
