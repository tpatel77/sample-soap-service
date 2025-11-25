package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "NonVeterinarianID", propOrder = {
        "npi"
})
public class PrescriberIdentification {

    @XmlElement(name = "NPI", required = true)
    protected String npi;

    public String getNPI() {
        return npi;
    }

    public void setNPI(String value) {
        this.npi = value;
    }

}
