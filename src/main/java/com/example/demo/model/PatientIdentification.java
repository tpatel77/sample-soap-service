package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PatientID", propOrder = {
        "patientAccountNumber"
})
public class PatientIdentification {

    @XmlElement(name = "PatientAccountNumber")
    protected String patientAccountNumber;

    public String getPatientAccountNumber() {
        return patientAccountNumber;
    }

    public void setPatientAccountNumber(String value) {
        this.patientAccountNumber = value;
    }

}
