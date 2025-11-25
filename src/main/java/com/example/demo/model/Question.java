package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QuestionType", propOrder = {
        "questionID",
        "sequenceNumber",
        "questionText",
        "questionType"
})
public class Question {

    @XmlElement(name = "QuestionID")
    protected String questionID;

    @XmlElement(name = "SequenceNumber")
    protected String sequenceNumber;

    @XmlElement(name = "QuestionText")
    protected String questionText;

    @XmlElement(name = "QuestionType")
    protected QuestionType questionType;

    public String getQuestionID() {
        return questionID;
    }

    public void setQuestionID(String value) {
        this.questionID = value;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String value) {
        this.sequenceNumber = value;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String value) {
        this.questionText = value;
    }

    public QuestionType getQuestionType() {
        return questionType;
    }

    public void setQuestionType(QuestionType value) {
        this.questionType = value;
    }
}
