package com.example.demo.service;

import com.example.demo.dto.PAInitiationRequestDTO;
import com.example.demo.exception.SoapProcessingException;
import com.example.demo.model.Message;
import com.example.demo.model.PAInitiationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class PARequestMappingServiceTest {

    @Autowired
    private PARequestMappingService service;

    @Test
    public void testMapToMessage_Success() {
        PAInitiationRequestDTO dto = createSampleDTO();

        Message message = service.mapToMessage(dto);

        assertNotNull(message);
        assertNotNull(message.getHeader());
        assertNotNull(message.getBody());

        PAInitiationRequest request = message.getBody().getPAInitiationRequest();
        assertNotNull(request);
        assertEquals("TEST123", request.getPAReferenceID());
        assertEquals("S", request.getPAPriorityIndicator());

        assertNotNull(request.getPatient());
        assertNotNull(request.getPrescriber());
        assertNotNull(request.getMedicationPrescribed());
    }

    @Test
    public void testMapToMessage_NullDTO() {
        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.mapToMessage(null));

        assertEquals("INVALID_INPUT", exception.getErrorCode());
    }

    @Test
    public void testMapToMessage_MissingPatient() {
        PAInitiationRequestDTO dto = createSampleDTO();
        dto.setPatient(null);

        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.mapToMessage(dto));

        assertEquals("MISSING_FIELDS", exception.getErrorCode());
        assertTrue(exception.getMessage().contains("Patient"));
    }

    @Test
    public void testMapToMessage_MissingPrescriber() {
        PAInitiationRequestDTO dto = createSampleDTO();
        dto.setPrescriber(null);

        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.mapToMessage(dto));

        assertEquals("MISSING_FIELDS", exception.getErrorCode());
        assertTrue(exception.getMessage().contains("Prescriber"));
    }

    @Test
    public void testMapToMessage_MissingMedication() {
        PAInitiationRequestDTO dto = createSampleDTO();
        dto.setMedication(null);

        SoapProcessingException exception = assertThrows(
                SoapProcessingException.class,
                () -> service.mapToMessage(dto));

        assertEquals("MISSING_FIELDS", exception.getErrorCode());
        assertTrue(exception.getMessage().contains("Medication"));
    }

    private PAInitiationRequestDTO createSampleDTO() {
        PAInitiationRequestDTO dto = new PAInitiationRequestDTO();
        dto.setPaReferenceId("TEST123");
        dto.setPaPriorityIndicator("S");

        // Patient
        PAInitiationRequestDTO.PatientDTO patient = new PAInitiationRequestDTO.PatientDTO();
        patient.setFirstName("John");
        patient.setLastName("Doe");
        patient.setDateOfBirth("1980-01-01");
        patient.setGender("M");

        PAInitiationRequestDTO.AddressDTO patientAddress = new PAInitiationRequestDTO.AddressDTO();
        patientAddress.setAddressLine1("123 Main St");
        patientAddress.setCity("Anytown");
        patientAddress.setState("CA");
        patientAddress.setPostalCode("12345");
        patient.setAddress(patientAddress);
        dto.setPatient(patient);

        // Prescriber
        PAInitiationRequestDTO.PrescriberDTO prescriber = new PAInitiationRequestDTO.PrescriberDTO();
        prescriber.setNpi("1234567890");
        prescriber.setFirstName("Jane");
        prescriber.setLastName("Smith");
        prescriber.setPhone("5551234567");
        dto.setPrescriber(prescriber);

        // Medication
        PAInitiationRequestDTO.MedicationDTO medication = new PAInitiationRequestDTO.MedicationDTO();
        medication.setDrugDescription("Test Drug");
        medication.setProductCode("12345678901");
        medication.setQuantity("30");
        medication.setDaysSupply("30");
        dto.setMedication(medication);

        return dto;
    }
}
