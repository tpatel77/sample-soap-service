package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Quantity", propOrder = {
        "value",
        "codeListQualifier",
        "quantityUnitOfMeasure"
})
public class Quantity {

    @XmlElement(name = "Value", required = true)
    protected String value;
    @XmlElement(name = "CodeListQualifier", required = true)
    protected String codeListQualifier;
    @XmlElement(name = "QuantityUnitOfMeasure")
    protected QuantityUnitOfMeasure quantityUnitOfMeasure;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getCodeListQualifier() {
        return codeListQualifier;
    }

    public void setCodeListQualifier(String value) {
        this.codeListQualifier = value;
    }

    public QuantityUnitOfMeasure getQuantityUnitOfMeasure() {
        return quantityUnitOfMeasure;
    }

    public void setQuantityUnitOfMeasure(QuantityUnitOfMeasure value) {
        this.quantityUnitOfMeasure = value;
    }

}
