package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PharmacyType", propOrder = {
        "identification",
        "businessName",
        "address",
        "communicationNumbers"
})
public class Pharmacy {

    @XmlElement(name = "Identification")
    protected Object identification; // Simplify or create specific class

    @XmlElement(name = "BusinessName")
    protected String businessName;

    @XmlElement(name = "Address")
    protected Address address;

    @XmlElement(name = "CommunicationNumbers")
    protected CommunicationNumbers communicationNumbers;

    public Object getIdentification() {
        return identification;
    }

    public void setIdentification(Object value) {
        this.identification = value;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String value) {
        this.businessName = value;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address value) {
        this.address = value;
    }

    public CommunicationNumbers getCommunicationNumbers() {
        return communicationNumbers;
    }

    public void setCommunicationNumbers(CommunicationNumbers value) {
        this.communicationNumbers = value;
    }
}
