package com.example.demo.service;

import com.example.demo.dto.PAResponseResult;
import com.example.demo.exception.SoapProcessingException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PAResponseProcessingServiceTest {

    @Autowired
    private PAResponseProcessingService service;

    @Test
    public void testProcessOpenResponse() throws Exception {
        String xmlContent = new String(Files.readAllBytes(
                Paths.get("src/main/resources/sample-painitopenresponse.xml")));

        PAResponseResult result = service.processPAResponse(xmlContent);

        assertNotNull(result);
        assertEquals("OPEN", result.getResponseType());
        assertEquals("51807616f3ee4a3eb8a68d350184eb87", result.getPaReferenceId());
        assertEquals("25-003290249", result.getPaCaseId());
        assertEquals(10, result.getQuestionCount());
        assertNotNull(result.getPaNote());
        assertEquals("Lando Caslast", result.getPatientName());
    }

    @Test
    public void testProcessClosedResponse() throws Exception {
        String xmlContent = new String(Files.readAllBytes(
                Paths.get("src/main/resources/pa-initcloseresponse.xml")));

        PAResponseResult result = service.processPAResponse(xmlContent);

        assertNotNull(result);
        assertEquals("CLOSED", result.getResponseType());
        assertEquals("BRG2JYQC", result.getPaReferenceId());
        assertEquals("BY", result.getReasonCode());
        assertNotNull(result.getPaNote());
        assertTrue(result.getPaNote().contains("cannot be processed electronically"));
        assertEquals("UAT25 CASLAST", result.getPatientName());
    }

    @Test
    public void testProcessNullXml() {
        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.processPAResponse(null));

        assertEquals("INVALID_INPUT", exception.getErrorCode());
        assertTrue(exception.getMessage().contains("cannot be null"));
    }

    @Test
    public void testProcessEmptyXml() {
        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.processPAResponse(""));

        assertEquals("INVALID_INPUT", exception.getErrorCode());
    }

    @Test
    public void testProcessInvalidXml() {
        String invalidXml = "<?xml version=\"1.0\"?><InvalidRoot>test</InvalidRoot>";

        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.processPAResponse(invalidXml));

        assertEquals("UNMARSHAL_ERROR", exception.getErrorCode());
    }
}
