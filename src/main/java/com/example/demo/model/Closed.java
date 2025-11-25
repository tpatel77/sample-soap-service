package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ClosedType", propOrder = {
        "reasonCode",
        "paNote"
})
public class Closed {

    @XmlElement(name = "ReasonCode")
    protected String reasonCode;

    @XmlElement(name = "PANote")
    protected String paNote;

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String value) {
        this.reasonCode = value;
    }

    public String getPANote() {
        return paNote;
    }

    public void setPANote(String value) {
        this.paNote = value;
    }
}
