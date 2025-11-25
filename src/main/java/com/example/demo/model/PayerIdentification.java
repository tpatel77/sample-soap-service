package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PayerID", propOrder = {
        "mutuallyDefined"
})
public class PayerIdentification {

    @XmlElement(name = "MutuallyDefined")
    protected String mutuallyDefined;

    public String getMutuallyDefined() {
        return mutuallyDefined;
    }

    public void setMutuallyDefined(String value) {
        this.mutuallyDefined = value;
    }

}
