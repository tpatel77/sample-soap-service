package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Primary", propOrder = {
        "code",
        "qualifier",
        "description"
})
public class Primary {

    @XmlElement(name = "Code", required = true)
    protected String code;
    @XmlElement(name = "Qualifier", required = true)
    protected String qualifier;
    @XmlElement(name = "Description")
    protected String description;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String value) {
        this.description = value;
    }

}
