package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ChoiceType", propOrder = {
        "choiceID",
        "sequenceNumber",
        "choiceText",
        "additionalFreeTextIndicator",
        "codedReference",
        "nextQuestionID"
})
public class Choice {

    @XmlElement(name = "ChoiceID")
    protected String choiceID;

    @XmlElement(name = "SequenceNumber")
    protected String sequenceNumber;

    @XmlElement(name = "ChoiceText")
    protected String choiceText;

    @XmlElement(name = "AdditionalFreeTextIndicator")
    protected String additionalFreeTextIndicator;

    @XmlElement(name = "CodedReference")
    protected Object codedReference; // Simplify

    @XmlElement(name = "NextQuestionID")
    protected String nextQuestionID;

    public String getChoiceID() {
        return choiceID;
    }

    public void setChoiceID(String value) {
        this.choiceID = value;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String value) {
        this.sequenceNumber = value;
    }

    public String getChoiceText() {
        return choiceText;
    }

    public void setChoiceText(String value) {
        this.choiceText = value;
    }

    public String getAdditionalFreeTextIndicator() {
        return additionalFreeTextIndicator;
    }

    public void setAdditionalFreeTextIndicator(String value) {
        this.additionalFreeTextIndicator = value;
    }

    public Object getCodedReference() {
        return codedReference;
    }

    public void setCodedReference(Object value) {
        this.codedReference = value;
    }

    public String getNextQuestionID() {
        return nextQuestionID;
    }

    public void setNextQuestionID(String value) {
        this.nextQuestionID = value;
    }
}
