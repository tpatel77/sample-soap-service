package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QuestionTypeType", propOrder = {
        "select"
})
public class QuestionType {

    @XmlElement(name = "Select")
    protected Select select;

    public Select getSelect() {
        return select;
    }

    public void setSelect(Select value) {
        this.select = value;
    }
}
