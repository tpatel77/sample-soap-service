package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DateType", propOrder = {
        "date"
})
public class DateOfBirth {

    @XmlElement(name = "Date", required = true)
    protected String date;

    public String getDate() {
        return date;
    }

    public void setDate(String value) {
        this.date = value;
    }

}
