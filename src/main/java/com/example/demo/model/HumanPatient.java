package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PatientMandatoryAddress", propOrder = {
        "identification",
        "name",
        "gender",
        "dateOfBirth",
        "address"
})
public class HumanPatient {

    @XmlElement(name = "Identification", required = true)
    protected PatientIdentification identification;
    @XmlElement(name = "Name", required = true)
    protected Name name;
    @XmlElement(name = "Gender", required = true)
    protected String gender;
    @XmlElement(name = "DateOfBirth", required = true)
    protected DateOfBirth dateOfBirth;
    @XmlElement(name = "Address", required = true)
    protected Address address;

    public PatientIdentification getIdentification() {
        return identification;
    }

    public void setIdentification(PatientIdentification value) {
        this.identification = value;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name value) {
        this.name = value;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String value) {
        this.gender = value;
    }

    public DateOfBirth getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(DateOfBirth value) {
        this.dateOfBirth = value;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address value) {
        this.address = value;
    }

}
