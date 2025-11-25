package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OpenType", propOrder = {
        "paCaseID",
        "deadlineForReply",
        "questionSet",
        "paNote"
})
public class Open {

    @XmlElement(name = "PACaseID")
    protected String paCaseID;

    @XmlElement(name = "DeadlineForReply")
    protected Object deadlineForReply; // Using Object for simplicity, or create a wrapper

    @XmlElement(name = "QuestionSet")
    protected QuestionSet questionSet;

    @XmlElement(name = "PANote")
    protected String paNote;

    public String getPACaseID() {
        return paCaseID;
    }

    public void setPACaseID(String value) {
        this.paCaseID = value;
    }

    public Object getDeadlineForReply() {
        return deadlineForReply;
    }

    public void setDeadlineForReply(Object value) {
        this.deadlineForReply = value;
    }

    public QuestionSet getQuestionSet() {
        return questionSet;
    }

    public void setQuestionSet(QuestionSet value) {
        this.questionSet = value;
    }

    public String getPANote() {
        return paNote;
    }

    public void setPANote(String value) {
        this.paNote = value;
    }
}
