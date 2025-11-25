package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BenefitsCoordinationRestricted", propOrder = {
        "payerIdentification",
        "payerName",
        "cardholderID",
        "groupID",
        "pbmMemberID"
})
public class BenefitsCoordination {

    @XmlElement(name = "PayerIdentification")
    protected PayerIdentification payerIdentification;
    @XmlElement(name = "PayerName")
    protected String payerName;
    @XmlElement(name = "CardholderID")
    protected String cardholderID;
    @XmlElement(name = "GroupID")
    protected String groupID;
    @XmlElement(name = "PBMMemberID")
    protected String pbmMemberID;

    public PayerIdentification getPayerIdentification() {
        return payerIdentification;
    }

    public void setPayerIdentification(PayerIdentification value) {
        this.payerIdentification = value;
    }

    public String getPayerName() {
        return payerName;
    }

    public void setPayerName(String value) {
        this.payerName = value;
    }

    public String getCardholderID() {
        return cardholderID;
    }

    public void setCardholderID(String value) {
        this.cardholderID = value;
    }

    public String getGroupID() {
        return groupID;
    }

    public void setGroupID(String value) {
        this.groupID = value;
    }

    public String getPBMMemberID() {
        return pbmMemberID;
    }

    public void setPBMMemberID(String value) {
        this.pbmMemberID = value;
    }

}
