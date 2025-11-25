package com.example.demo.model;

import com.example.demo.model.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class DetailedRequestTest {

    @Test
    public void testDetailedRequestParsing() throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/samp.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        // Print detailed validation results
        System.out.println("\n=== Detailed Validation Results for samp.xml (PAInitiationRequest) ===\n");

        // Header
        System.out.println("Header:");
        System.out.println("  MessageID: " + message.getHeader().getMessageID());
        System.out.println("  From: " + message.getHeader().getFrom());
        System.out.println("  To: " + message.getHeader().getTo());
        System.out.println("  SentTime: " + message.getHeader().getSentTime());
        System.out.println("  TestMessage: " + message.getHeader().getTestMessage());
        System.out.println();

        // Request
        PAInitiationRequest request = message.getBody().getPAInitiationRequest();
        assertNotNull(request, "PAInitiationRequest should not be null");

        System.out.println("PAInitiationRequest:");
        System.out.println("  PAReferenceID: " + request.getPAReferenceID());
        System.out.println("  PAPriorityIndicator: " + request.getPAPriorityIndicator());
        System.out.println();

        // BenefitsCoordination
        if (request.getBenefitsCoordination() != null && !request.getBenefitsCoordination().isEmpty()) {
            BenefitsCoordination bc = request.getBenefitsCoordination().get(0);
            System.out.println("Benefits Coordination:");
            if (bc.getPayerIdentification() != null) {
                System.out.println("  Payer ID (MutuallyDefined): " + bc.getPayerIdentification().getMutuallyDefined());
            }
            System.out.println("  Payer Name: " + bc.getPayerName());
            System.out.println("  Cardholder ID: " + bc.getCardholderID());
            System.out.println("  Group ID: " + bc.getGroupID());
            System.out.println("  PBM Member ID: " + bc.getPBMMemberID());
            System.out.println();
        }

        // Patient
        if (request.getPatient() != null && request.getPatient().getHumanPatient() != null) {
            HumanPatient patient = request.getPatient().getHumanPatient();
            System.out.println("Patient:");
            if (patient.getIdentification() != null) {
                System.out
                        .println("  Patient Account Number: " + patient.getIdentification().getPatientAccountNumber());
            }
            System.out.println("  Name: " + patient.getName().getFirstName() + " " + patient.getName().getLastName());
            System.out.println("  Gender: " + patient.getGender());
            System.out.println("  DOB: " + patient.getDateOfBirth().getDate());
            if (patient.getAddress() != null) {
                System.out.println("  Address: " + patient.getAddress().getAddressLine1() + ", " +
                        patient.getAddress().getCity() + ", " + patient.getAddress().getStateProvince() +
                        " " + patient.getAddress().getPostalCode());
            }
            System.out.println();
        }

        // Prescriber
        if (request.getPrescriber() != null && request.getPrescriber().getNonVeterinarian() != null) {
            NonVeterinarian prescriber = request.getPrescriber().getNonVeterinarian();
            System.out.println("Prescriber:");
            if (prescriber.getIdentification() != null) {
                System.out.println("  NPI: " + prescriber.getIdentification().getNPI());
            }
            System.out.println(
                    "  Name: " + prescriber.getName().getFirstName() + " " + prescriber.getName().getLastName());
            if (prescriber.getAddress() != null) {
                System.out.println("  Address: " + prescriber.getAddress().getAddressLine1() + ", " +
                        prescriber.getAddress().getCity() + ", " + prescriber.getAddress().getStateProvince());
            }
            if (prescriber.getCommunicationNumbers() != null) {
                if (prescriber.getCommunicationNumbers().getPrimaryTelephone() != null) {
                    System.out.println(
                            "  Phone: " + prescriber.getCommunicationNumbers().getPrimaryTelephone().getNumber());
                }
                if (prescriber.getCommunicationNumbers().getFax() != null) {
                    System.out.println("  Fax: " + prescriber.getCommunicationNumbers().getFax().getNumber());
                }
            }
            System.out.println();
        }

        // Medication
        if (request.getMedicationPrescribed() != null) {
            MedicationPrescribed med = request.getMedicationPrescribed();
            System.out.println("Medication Prescribed:");
            System.out.println("  Drug: " + med.getDrugDescription());
            if (med.getDrugCoded() != null && med.getDrugCoded().getProductCode() != null) {
                System.out.println("  Product Code: " + med.getDrugCoded().getProductCode().getCode() +
                        " (" + med.getDrugCoded().getProductCode().getQualifier() + ")");
            }
            System.out.println("  Quantity: " + med.getQuantity().getValue() + " " +
                    med.getQuantity().getQuantityUnitOfMeasure().getCode());
            System.out.println("  Days Supply: " + med.getDaysSupply());
            System.out.println("  Substitutions: " + med.getSubstitutions());

            if (med.getDiagnosis() != null && !med.getDiagnosis().isEmpty()) {
                System.out.println("  Diagnosis:");
                for (Diagnosis diag : med.getDiagnosis()) {
                    if (diag.getPrimary() != null) {
                        System.out.println("    - " + diag.getPrimary().getCode() + " (" +
                                diag.getPrimary().getQualifier() + "): " +
                                diag.getPrimary().getDescription());
                    }
                }
            }
            System.out.println();
        }

        System.out.println("=== Validation Successful! All request data parsed correctly ===\n");

        // Assertions
        assertEquals("BN2EDUG7TEJASTEST", request.getPAReferenceID());
        assertEquals("S", request.getPAPriorityIndicator());

        // Verify patient details
        assertEquals("SHAFAXD", request.getPatient().getHumanPatient().getName().getFirstName());
        assertEquals("QAFAXD01", request.getPatient().getHumanPatient().getName().getLastName());
        assertEquals("M", request.getPatient().getHumanPatient().getGender());
        assertEquals("1945-01-21", request.getPatient().getHumanPatient().getDateOfBirth().getDate());

        // Verify prescriber
        assertEquals("2632373512", request.getPrescriber().getNonVeterinarian().getIdentification().getNPI());
        assertEquals("JAYNA", request.getPrescriber().getNonVeterinarian().getName().getFirstName());
        assertEquals("LEE", request.getPrescriber().getNonVeterinarian().getName().getLastName());

        // Verify medication details
        assertEquals("Cialis 5MG OR TABS", request.getMedicationPrescribed().getDrugDescription());
        assertEquals("00002446230", request.getMedicationPrescribed().getDrugCoded().getProductCode().getCode());
        assertEquals("30", request.getMedicationPrescribed().getQuantity().getValue());
        assertEquals("30", request.getMedicationPrescribed().getDaysSupply());
    }
}
