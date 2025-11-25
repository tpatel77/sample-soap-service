package com.example.demo.util;

import com.example.demo.model.*;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

import java.io.File;

public class XmlValidator {

    public static void main(String[] args) throws Exception {
        JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        File xmlFile = new File("src/main/resources/sample-painitopenresponse.xml");
        Message message = (Message) unmarshaller.unmarshal(xmlFile);

        System.out.println("=== XML Validation Results ===\n");

        // Header Info
        System.out.println("Header:");
        System.out.println("  MessageID: " + message.getHeader().getMessageID());
        System.out.println("  From: " + message.getHeader().getFrom());
        System.out.println("  To: " + message.getHeader().getTo());
        System.out.println();

        // Response Info
        PAInitiationResponse response = message.getBody().getPAInitiationResponse();
        System.out.println("PAInitiationResponse:");
        System.out.println("  PAReferenceID: " + response.getPAReferenceID());
        System.out.println("  PAPriorityIndicator: " + response.getPAPriorityIndicator());
        System.out.println();

        // Patient Info
        if (response.getPatient() != null && response.getPatient().getHumanPatient() != null) {
            HumanPatient patient = response.getPatient().getHumanPatient();
            System.out.println("Patient:");
            System.out.println("  Name: " + patient.getName().getFirstName() + " " + patient.getName().getLastName());
            System.out.println("  Gender: " + patient.getGender());
            System.out.println("  DOB: " + patient.getDateOfBirth().getDate());
            System.out.println();
        }

        // Prescriber Info
        if (response.getPrescriber() != null && response.getPrescriber().getNonVeterinarian() != null) {
            NonVeterinarian prescriber = response.getPrescriber().getNonVeterinarian();
            System.out.println("Prescriber:");
            System.out.println(
                    "  Name: " + prescriber.getName().getFirstName() + " " + prescriber.getName().getLastName());
            System.out.println("  NPI: " + prescriber.getIdentification().getNPI());
            System.out.println();
        }

        // Medication Info
        if (response.getMedicationPrescribed() != null) {
            MedicationPrescribed med = response.getMedicationPrescribed();
            System.out.println("Medication:");
            System.out.println("  Description: " + med.getDrugDescription());
            System.out.println("  Quantity: " + med.getQuantity().getValue());
            System.out.println("  Days Supply: " + med.getDaysSupply());
            if (med.getSig() != null) {
                System.out.println("  Sig: " + med.getSig().getSigText());
            }
            System.out.println();
        }

        // Response Status
        ResponseStatus status = response.getResponse().getResponseStatus();
        if (status.getOpen() != null) {
            Open open = status.getOpen();
            System.out.println("Response Status: OPEN");
            System.out.println("  PACaseID: " + open.getPACaseID());
            System.out.println("  PANote: " + open.getPANote());

            if (open.getQuestionSet() != null && open.getQuestionSet().getQuestion() != null) {
                System.out.println("\n  Questions (" + open.getQuestionSet().getQuestion().size() + " total):");
                for (int i = 0; i < Math.min(3, open.getQuestionSet().getQuestion().size()); i++) {
                    Question q = open.getQuestionSet().getQuestion().get(i);
                    System.out.println("\n  Question " + (i + 1) + ":");
                    System.out.println("    ID: " + q.getQuestionID());
                    System.out.println("    Text: "
                            + q.getQuestionText().substring(0, Math.min(80, q.getQuestionText().length())) + "...");

                    if (q.getQuestionType() != null && q.getQuestionType().getSelect() != null) {
                        Select select = q.getQuestionType().getSelect();
                        System.out.println("    Select Multiple: " + select.getSelectMultiple());
                        System.out.println("    Choices: " + select.getChoice().size());
                    }
                }

                if (open.getQuestionSet().getQuestion().size() > 3) {
                    System.out.println(
                            "\n  ... and " + (open.getQuestionSet().getQuestion().size() - 3) + " more questions");
                }
            }
        } else if (status.getClosed() != null) {
            Closed closed = status.getClosed();
            System.out.println("Response Status: CLOSED");
            System.out.println("  ReasonCode: " + closed.getReasonCode());
            System.out.println("  PANote: " + closed.getPANote());
        }

        System.out.println("\n=== Validation Successful! ===");
    }
}
