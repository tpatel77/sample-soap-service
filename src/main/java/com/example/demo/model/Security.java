package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SecurityType", propOrder = {
        "sender",
        "receiver"
})
public class Security {

    @XmlElement(name = "Sender")
    protected Sender sender;
    @XmlElement(name = "Receiver")
    protected Receiver receiver;

    public Sender getSender() {
        return sender;
    }

    public void setSender(Sender value) {
        this.sender = value;
    }

    public Receiver getReceiver() {
        return receiver;
    }

    public void setReceiver(Receiver value) {
        this.receiver = value;
    }

}
