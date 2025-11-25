package com.example.demo.model;

import com.example.demo.model.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class DetailedClosedResponseTest {

    @Test
    public void testDetailedClosedResponseParsing() throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/pa-initcloseresponse.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        // Print detailed validation results
        System.out.println("\n=== Detailed Validation Results for pa-initcloseresponse.xml ===\n");

        // Header
        System.out.println("Header:");
        System.out.println("  MessageID: " + message.getHeader().getMessageID());
        System.out.println("  From: " + message.getHeader().getFrom());
        System.out.println("  To: " + message.getHeader().getTo());
        System.out.println("  SentTime: " + message.getHeader().getSentTime());
        System.out.println();

        // Response
        PAInitiationResponse response = message.getBody().getPAInitiationResponse();
        System.out.println("PAInitiationResponse:");
        System.out.println("  PAReferenceID: " + response.getPAReferenceID());
        System.out.println("  Priority: " + response.getPAPriorityIndicator());
        System.out.println();

        // BenefitsCoordination
        if (response.getBenefitsCoordination() != null && !response.getBenefitsCoordination().isEmpty()) {
            BenefitsCoordination bc = response.getBenefitsCoordination().get(0);
            System.out.println("Benefits Coordination:");
            System.out.println("  Payer Name: " + bc.getPayerName());
            System.out.println("  Cardholder ID: " + bc.getCardholderID());
            System.out.println("  Group ID: " + bc.getGroupID());
            System.out.println();
        }

        // Patient
        if (response.getPatient() != null && response.getPatient().getHumanPatient() != null) {
            HumanPatient patient = response.getPatient().getHumanPatient();
            System.out.println("Patient:");
            System.out.println("  Name: " + patient.getName().getFirstName() + " " + patient.getName().getLastName());
            System.out.println("  Gender: " + patient.getGender());
            System.out.println("  DOB: " + patient.getDateOfBirth().getDate());
            if (patient.getAddress() != null) {
                System.out.println("  Address: " + patient.getAddress().getAddressLine1() + ", " +
                        patient.getAddress().getCity() + ", " + patient.getAddress().getStateProvince());
            }
            System.out.println();
        }

        // Prescriber
        if (response.getPrescriber() != null && response.getPrescriber().getNonVeterinarian() != null) {
            NonVeterinarian prescriber = response.getPrescriber().getNonVeterinarian();
            System.out.println("Prescriber:");
            System.out.println(
                    "  Name: " + prescriber.getName().getFirstName() + " " + prescriber.getName().getLastName());
            System.out.println("  NPI: " + prescriber.getIdentification().getNPI());
            if (prescriber.getAddress() != null) {
                System.out.println("  Address: " + prescriber.getAddress().getAddressLine1() + ", " +
                        prescriber.getAddress().getCity() + ", " + prescriber.getAddress().getStateProvince());
            }
            System.out.println();
        }

        // Medication
        if (response.getMedicationPrescribed() != null) {
            MedicationPrescribed med = response.getMedicationPrescribed();
            System.out.println("Medication:");
            System.out.println("  Drug: " + med.getDrugDescription());
            if (med.getDrugCoded() != null && med.getDrugCoded().getProductCode() != null) {
                System.out.println("  Product Code: " + med.getDrugCoded().getProductCode().getCode() +
                        " (" + med.getDrugCoded().getProductCode().getQualifier() + ")");
            }
            System.out.println("  Quantity: " + med.getQuantity().getValue());
            System.out.println("  Days Supply: " + med.getDaysSupply());
            System.out.println("  Substitutions: " + med.getSubstitutions());

            if (med.getDiagnosis() != null && !med.getDiagnosis().isEmpty()) {
                Diagnosis diag = med.getDiagnosis().get(0);
                if (diag.getPrimary() != null) {
                    System.out.println("  Diagnosis: " + diag.getPrimary().getCode() + " - " +
                            diag.getPrimary().getDescription());
                }
            }
            System.out.println();
        }

        // Response Status - CLOSED
        ResponseStatus status = response.getResponse().getResponseStatus();
        assertNotNull(status, "ResponseStatus should exist");
        assertNotNull(status.getClosed(), "Response should be CLOSED");
        assertNull(status.getOpen(), "Open should be null for closed response");

        Closed closed = status.getClosed();

        System.out.println("Response Status: CLOSED");
        System.out.println("  Reason Code: " + closed.getReasonCode());
        System.out.println("  PA Note: " + closed.getPANote());
        System.out.println();

        System.out.println("=== Validation Successful! All data parsed correctly ===\n");

        // Assertions
        assertEquals("BRG2JYQC", response.getPAReferenceID());
        assertEquals("S", response.getPAPriorityIndicator());
        assertEquals("BY", closed.getReasonCode());
        assertTrue(closed.getPANote().contains("cannot be processed electronically"));
        assertTrue(closed.getPANote().contains("Message 1000"));

        // Verify patient details
        assertEquals("UAT25", response.getPatient().getHumanPatient().getName().getFirstName());
        assertEquals("CASLAST", response.getPatient().getHumanPatient().getName().getLastName());
        assertEquals("F", response.getPatient().getHumanPatient().getGender());

        // Verify medication details
        assertEquals("Prolia 60MG/ML SC SOSY", response.getMedicationPrescribed().getDrugDescription());
        assertEquals("1", response.getMedicationPrescribed().getQuantity().getValue());
        assertEquals("30", response.getMedicationPrescribed().getDaysSupply());
    }
}
