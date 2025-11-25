package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAInitiationRequest", propOrder = {
        "paReferenceID",
        "paPriorityIndicator",
        "benefitsCoordination",
        "patient",
        "prescriber",
        "medicationPrescribed"
})
public class PAInitiationRequest {

    @XmlElement(name = "PAReferenceID")
    protected String paReferenceID;
    @XmlElement(name = "PAPriorityIndicator")
    protected String paPriorityIndicator;
    @XmlElement(name = "BenefitsCoordination")
    protected List<BenefitsCoordination> benefitsCoordination;
    @XmlElement(name = "Patient", required = true)
    protected Patient patient;
    @XmlElement(name = "Prescriber", required = true)
    protected Prescriber prescriber;
    @XmlElement(name = "MedicationPrescribed", required = true)
    protected MedicationPrescribed medicationPrescribed;

    public String getPAReferenceID() {
        return paReferenceID;
    }

    public void setPAReferenceID(String value) {
        this.paReferenceID = value;
    }

    public String getPAPriorityIndicator() {
        return paPriorityIndicator;
    }

    public void setPAPriorityIndicator(String value) {
        this.paPriorityIndicator = value;
    }

    public List<BenefitsCoordination> getBenefitsCoordination() {
        if (benefitsCoordination == null) {
            benefitsCoordination = new ArrayList<BenefitsCoordination>();
        }
        return this.benefitsCoordination;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient value) {
        this.patient = value;
    }

    public Prescriber getPrescriber() {
        return prescriber;
    }

    public void setPrescriber(Prescriber value) {
        this.prescriber = value;
    }

    public MedicationPrescribed getMedicationPrescribed() {
        return medicationPrescribed;
    }

    public void setMedicationPrescribed(MedicationPrescribed value) {
        this.medicationPrescribed = value;
    }

}
