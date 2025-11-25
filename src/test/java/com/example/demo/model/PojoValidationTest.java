package com.example.demo.model;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class PojoValidationTest {

    @Test
    public void testUnmarshalClosedResponse() throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/pa-initcloseresponse.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        assertNotNull(message);
        assertNotNull(message.getBody());
        assertNotNull(message.getBody().getPAInitiationResponse());

        PAInitiationResponse response = message.getBody().getPAInitiationResponse();
        assertEquals("BRG2JYQC", response.getPAReferenceID());
        assertEquals("S", response.getPAPriorityIndicator());

        assertNotNull(response.getResponse());
        assertNotNull(response.getResponse().getResponseStatus());
        assertNotNull(response.getResponse().getResponseStatus().getClosed());

        Closed closed = response.getResponse().getResponseStatus().getClosed();
        assertEquals("BY", closed.getReasonCode());
        assertNotNull(closed.getPANote());
        assertTrue(closed.getPANote().contains("cannot be processed electronically"));
    }

    @Test
    public void testUnmarshalOpenResponse() throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/sample-painitopenresponse.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        assertNotNull(message);
        assertNotNull(message.getBody());
        assertNotNull(message.getBody().getPAInitiationResponse());

        PAInitiationResponse response = message.getBody().getPAInitiationResponse();
        assertEquals("51807616f3ee4a3eb8a68d350184eb87", response.getPAReferenceID());
        assertEquals("S", response.getPAPriorityIndicator());

        assertNotNull(response.getResponse());
        assertNotNull(response.getResponse().getResponseStatus());
        assertNotNull(response.getResponse().getResponseStatus().getOpen());

        Open open = response.getResponse().getResponseStatus().getOpen();
        assertEquals("25-003290249", open.getPACaseID());
        assertNotNull(open.getQuestionSet());
        assertNotNull(open.getQuestionSet().getQuestion());
        assertFalse(open.getQuestionSet().getQuestion().isEmpty());

        // Validate first question
        Question firstQuestion = open.getQuestionSet().getQuestion().get(0);
        assertEquals("596939", firstQuestion.getQuestionID());
        assertNotNull(firstQuestion.getQuestionText());
        assertTrue(firstQuestion.getQuestionText().contains("type 2 diabetes mellitus"));
    }
}
