package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProductCode", propOrder = {
        "code",
        "qualifier"
})
public class ProductCode {

    @XmlElement(name = "Code", required = true)
    protected String code;
    @XmlElement(name = "Qualifier", required = true)
    protected String qualifier;

    public String getCode() {
        return code;
    }

    public void setCode(String value) {
        this.code = value;
    }

    public String getQualifier() {
        return qualifier;
    }

    public void setQualifier(String value) {
        this.qualifier = value;
    }

}
