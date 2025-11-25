package com.example.demo.model;

import java.io.File;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;

public class Main {
    public static void main(String[] args) {
        try {
            File file = new File("samp.xml");
            JAXBContext jaxbContext = JAXBContext.newInstance(Message.class);
            Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
            Message message = (Message) jaxbUnmarshaller.unmarshal(file);

            System.out.println("Message Unmarshalled Successfully!");
            System.out.println("MessageID: " + message.getHeader().getMessageID());
            System.out.println("From: " + message.getHeader().getFrom());
            System.out.println("To: " + message.getHeader().getTo());

            PAInitiationRequest request = message.getBody().getPAInitiationRequest();
            System.out.println("PA Reference ID: " + request.getPAReferenceID());
            System.out.println("Patient Last Name: " + request.getPatient().getHumanPatient().getName().getLastName());
            System.out.println(
                    "Prescriber NPI: " + request.getPrescriber().getNonVeterinarian().getIdentification().getNPI());
            System.out.println("Drug Description: " + request.getMedicationPrescribed().getDrugDescription());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
