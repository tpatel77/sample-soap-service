package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QuestionSetType", propOrder = {
        "header",
        "question"
})
public class QuestionSet {

    @XmlElement(name = "Header")
    protected Object header; // Simplify for now or create QuestionSetHeader

    @XmlElement(name = "Question")
    protected List<Question> question;

    public Object getHeader() {
        return header;
    }

    public void setHeader(Object value) {
        this.header = value;
    }

    public List<Question> getQuestion() {
        return question;
    }

    public void setQuestion(List<Question> value) {
        this.question = value;
    }
}
