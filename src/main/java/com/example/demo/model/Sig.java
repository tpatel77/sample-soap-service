package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SigType", propOrder = {
        "sigText"
})
public class Sig {

    @XmlElement(name = "SigText")
    protected String sigText;

    public String getSigText() {
        return sigText;
    }

    public void setSigText(String value) {
        this.sigText = value;
    }
}
