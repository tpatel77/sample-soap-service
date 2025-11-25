package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAInitiationResponseType", propOrder = {
        "requestReferenceNumber",
        "paReferenceID",
        "paPriorityIndicator",
        "benefitsCoordination",
        "patient",
        "pharmacy",
        "prescriber",
        "medicationPrescribed",
        "response"
})
public class PAInitiationResponse {

    @XmlElement(name = "RequestReferenceNumber")
    protected String requestReferenceNumber;
    @XmlElement(name = "PAReferenceID")
    protected String paReferenceID;
    @XmlElement(name = "PAPriorityIndicator")
    protected String paPriorityIndicator;
    @XmlElement(name = "BenefitsCoordination")
    protected List<BenefitsCoordination> benefitsCoordination;
    @XmlElement(name = "Patient")
    protected Patient patient;
    @XmlElement(name = "Pharmacy")
    protected Pharmacy pharmacy;
    @XmlElement(name = "Prescriber")
    protected Prescriber prescriber;
    @XmlElement(name = "MedicationPrescribed")
    protected MedicationPrescribed medicationPrescribed;
    @XmlElement(name = "Response")
    protected Response response;

    public String getRequestReferenceNumber() {
        return requestReferenceNumber;
    }

    public void setRequestReferenceNumber(String value) {
        this.requestReferenceNumber = value;
    }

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

    public Pharmacy getPharmacy() {
        return pharmacy;
    }

    public void setPharmacy(Pharmacy value) {
        this.pharmacy = value;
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

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response value) {
        this.response = value;
    }
}
