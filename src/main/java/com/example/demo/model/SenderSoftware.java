package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SenderSoftwareType", propOrder = {
        "senderSoftwareDeveloper",
        "senderSoftwareProduct",
        "senderSoftwareVersionRelease"
})
public class SenderSoftware {

    @XmlElement(name = "SenderSoftwareDeveloper", required = true)
    protected String senderSoftwareDeveloper;
    @XmlElement(name = "SenderSoftwareProduct", required = true)
    protected String senderSoftwareProduct;
    @XmlElement(name = "SenderSoftwareVersionRelease", required = true)
    protected String senderSoftwareVersionRelease;

    public String getSenderSoftwareDeveloper() {
        return senderSoftwareDeveloper;
    }

    public void setSenderSoftwareDeveloper(String value) {
        this.senderSoftwareDeveloper = value;
    }

    public String getSenderSoftwareProduct() {
        return senderSoftwareProduct;
    }

    public void setSenderSoftwareProduct(String value) {
        this.senderSoftwareProduct = value;
    }

    public String getSenderSoftwareVersionRelease() {
        return senderSoftwareVersionRelease;
    }

    public void setSenderSoftwareVersionRelease(String value) {
        this.senderSoftwareVersionRelease = value;
    }

}
