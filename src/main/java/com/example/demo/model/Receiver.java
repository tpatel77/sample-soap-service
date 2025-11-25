package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ReceiverIdentificationType", propOrder = {
        "tertiaryIdentification"
})
public class Receiver {

    @XmlElement(name = "TertiaryIdentification")
    protected String tertiaryIdentification;

    public String getTertiaryIdentification() {
        return tertiaryIdentification;
    }

    public void setTertiaryIdentification(String value) {
        this.tertiaryIdentification = value;
    }

}
