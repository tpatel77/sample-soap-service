package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MandatoryPrescriber", propOrder = {
        "identification",
        "name",
        "address",
        "communicationNumbers"
})
public class NonVeterinarian {

    @XmlElement(name = "Identification", required = true)
    protected PrescriberIdentification identification;
    @XmlElement(name = "Name", required = true)
    protected Name name;
    @XmlElement(name = "Address", required = true)
    protected Address address;
    @XmlElement(name = "CommunicationNumbers", required = true)
    protected CommunicationNumbers communicationNumbers;

    public PrescriberIdentification getIdentification() {
        return identification;
    }

    public void setIdentification(PrescriberIdentification value) {
        this.identification = value;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name value) {
        this.name = value;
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
