package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SelectType", propOrder = {
        "selectMultiple",
        "choice"
})
public class Select {

    @XmlElement(name = "SelectMultiple")
    protected String selectMultiple;

    @XmlElement(name = "Choice")
    protected List<Choice> choice;

    public String getSelectMultiple() {
        return selectMultiple;
    }

    public void setSelectMultiple(String value) {
        this.selectMultiple = value;
    }

    public List<Choice> getChoice() {
        return choice;
    }

    public void setChoice(List<Choice> value) {
        this.choice = value;
    }
}
