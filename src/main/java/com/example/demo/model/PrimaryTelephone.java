package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PrimaryTelephone", propOrder = {
        "number"
})
public class PrimaryTelephone {

    @XmlElement(name = "Number", required = true)
    protected String number;

    public String getNumber() {
        return number;
    }

    public void setNumber(String value) {
        this.number = value;
    }

}
