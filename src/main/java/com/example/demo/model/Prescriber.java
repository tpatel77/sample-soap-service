package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MandatoryPrescriberChoice", propOrder = {
        "nonVeterinarian"
})
public class Prescriber {

    @XmlElement(name = "NonVeterinarian", required = true)
    protected NonVeterinarian nonVeterinarian;

    public NonVeterinarian getNonVeterinarian() {
        return nonVeterinarian;
    }

    public void setNonVeterinarian(NonVeterinarian value) {
        this.nonVeterinarian = value;
    }

}
