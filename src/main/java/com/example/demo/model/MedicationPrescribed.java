package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAandREMsPrescribedMedication", propOrder = {
        "drugDescription",
        "drugCoded",
        "quantity",
        "daysSupply",
        "sig",
        "substitutions",
        "diagnosis"
})
public class MedicationPrescribed {

    @XmlElement(name = "DrugDescription", required = true)
    protected String drugDescription;
    @XmlElement(name = "DrugCoded")
    protected DrugCoded drugCoded;
    @XmlElement(name = "Quantity", required = true)
    protected Quantity quantity;
    @XmlElement(name = "DaysSupply")
    protected String daysSupply;
    @XmlElement(name = "Sig")
    protected Sig sig;
    @XmlElement(name = "Substitutions")
    protected String substitutions;
    @XmlElement(name = "Diagnosis")
    protected List<Diagnosis> diagnosis;

    public String getDrugDescription() {
        return drugDescription;
    }

    public void setDrugDescription(String value) {
        this.drugDescription = value;
    }

    public DrugCoded getDrugCoded() {
        return drugCoded;
    }

    public void setDrugCoded(DrugCoded value) {
        this.drugCoded = value;
    }

    public Quantity getQuantity() {
        return quantity;
    }

    public void setQuantity(Quantity value) {
        this.quantity = value;
    }

    public String getDaysSupply() {
        return daysSupply;
    }

    public void setDaysSupply(String value) {
        this.daysSupply = value;
    }

    public Sig getSig() {
        return sig;
    }

    public void setSig(Sig value) {
        this.sig = value;
    }

    public String getSubstitutions() {
        return substitutions;
    }

    public void setSubstitutions(String value) {
        this.substitutions = value;
    }

    public List<Diagnosis> getDiagnosis() {
        if (diagnosis == null) {
            diagnosis = new ArrayList<Diagnosis>();
        }
        return this.diagnosis;
    }

}
