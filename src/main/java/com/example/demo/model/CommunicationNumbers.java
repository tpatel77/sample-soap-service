package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CommunicationNumbersType", propOrder = {
        "primaryTelephone",
        "fax"
})
public class CommunicationNumbers {

    @XmlElement(name = "PrimaryTelephone", required = true)
    protected PrimaryTelephone primaryTelephone;
    @XmlElement(name = "Fax")
    protected Fax fax;

    public PrimaryTelephone getPrimaryTelephone() {
        return primaryTelephone;
    }

    public void setPrimaryTelephone(PrimaryTelephone value) {
        this.primaryTelephone = value;
    }

    public Fax getFax() {
        return fax;
    }

    public void setFax(Fax value) {
        this.fax = value;
    }

}
