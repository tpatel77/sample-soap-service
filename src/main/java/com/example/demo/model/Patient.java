package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PatientMandatoryAddressType", propOrder = {
        "humanPatient"
})
public class Patient {

    @XmlElement(name = "HumanPatient", required = true)
    protected HumanPatient humanPatient;

    public HumanPatient getHumanPatient() {
        return humanPatient;
    }

    public void setHumanPatient(HumanPatient value) {
        this.humanPatient = value;
    }

}
