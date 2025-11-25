package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DiagnosisRestricted", propOrder = {
        "clinicalInformationQualifier",
        "primary"
})
public class Diagnosis {

    @XmlElement(name = "ClinicalInformationQualifier", required = true)
    protected String clinicalInformationQualifier;
    @XmlElement(name = "Primary", required = true)
    protected Primary primary;

    public String getClinicalInformationQualifier() {
        return clinicalInformationQualifier;
    }

    public void setClinicalInformationQualifier(String value) {
        this.clinicalInformationQualifier = value;
    }

    public Primary getPrimary() {
        return primary;
    }

    public void setPrimary(Primary value) {
        this.primary = value;
    }

}
