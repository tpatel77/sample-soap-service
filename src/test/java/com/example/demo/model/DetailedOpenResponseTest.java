package com.example.demo.model;

import com.example.demo.model.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class DetailedOpenResponseTest {

    @Test
    public void testDetailedOpenResponseParsing() throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/sample-painitopenresponse.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        // Print detailed validation results
        System.out.println("\n=== Detailed Validation Results for sample-painitopenresponse.xml ===\n");

        // Header
        System.out.println("Header:");
        System.out.println("  MessageID: " + message.getHeader().getMessageID());
        System.out.println("  From: " + message.getHeader().getFrom());
        System.out.println("  To: " + message.getHeader().getTo());
        System.out.println();

        // Response
        PAInitiationResponse response = message.getBody().getPAInitiationResponse();
        System.out.println("PAInitiationResponse:");
        System.out.println("  PAReferenceID: " + response.getPAReferenceID());
        System.out.println("  Priority: " + response.getPAPriorityIndicator());
        System.out.println();

        // Patient
        if (response.getPatient() != null && response.getPatient().getHumanPatient() != null) {
            HumanPatient patient = response.getPatient().getHumanPatient();
            System.out.println("Patient:");
            System.out.println("  Name: " + patient.getName().getFirstName() + " " + patient.getName().getLastName());
            System.out.println("  Gender: " + patient.getGender());
            System.out.println("  DOB: " + patient.getDateOfBirth().getDate());
            System.out.println();
        }

        // Medication
        if (response.getMedicationPrescribed() != null) {
            MedicationPrescribed med = response.getMedicationPrescribed();
            System.out.println("Medication:");
            System.out.println("  Drug: " + med.getDrugDescription());
            System.out.println("  Quantity: " + med.getQuantity().getValue());
            System.out.println("  Days Supply: " + med.getDaysSupply());
            if (med.getSig() != null) {
                System.out.println("  Instructions: " + med.getSig().getSigText());
            }
            System.out.println();
        }

        // Response Status - OPEN
        Open open = response.getResponse().getResponseStatus().getOpen();
        assertNotNull(open, "Response should be OPEN");

        System.out.println("Response Status: OPEN");
        System.out.println("  Case ID: " + open.getPACaseID());
        System.out.println("  Note: " + open.getPANote());
        System.out.println();

        // QuestionSet
        assertNotNull(open.getQuestionSet(), "QuestionSet should exist");
        assertNotNull(open.getQuestionSet().getQuestion(), "Questions should exist");
        assertFalse(open.getQuestionSet().getQuestion().isEmpty(), "Questions list should not be empty");

        int totalQuestions = open.getQuestionSet().getQuestion().size();
        System.out.println("QuestionSet: " + totalQuestions + " questions found");
        System.out.println();

        // Show first 3 questions in detail
        for (int i = 0; i < Math.min(3, totalQuestions); i++) {
            Question q = open.getQuestionSet().getQuestion().get(i);
            System.out.println("Question #" + (i + 1) + ":");
            System.out.println("  ID: " + q.getQuestionID());
            System.out.println("  Sequence: " + q.getSequenceNumber());
            System.out.println(
                    "  Text: " + q.getQuestionText().substring(0, Math.min(100, q.getQuestionText().length())) + "...");

            if (q.getQuestionType() != null && q.getQuestionType().getSelect() != null) {
                Select select = q.getQuestionType().getSelect();
                System.out.println("  Type: Select (" + select.getChoice().size() + " choices)");

                for (Choice choice : select.getChoice()) {
                    System.out.println("    - " + choice.getChoiceText() + " (ID: " + choice.getChoiceID() + ", Next: "
                            + choice.getNextQuestionID() + ")");
                }
            }
            System.out.println();
        }

        System.out.println("=== Validation Successful! All data parsed correctly ===\n");

        // Assertions
        assertEquals("51807616f3ee4a3eb8a68d350184eb87", response.getPAReferenceID());
        assertEquals("25-003290249", open.getPACaseID());
        assertEquals(10, totalQuestions, "Should have 10 questions");
        assertEquals("596939", open.getQuestionSet().getQuestion().get(0).getQuestionID());
    }
}
