package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HeaderType", propOrder = {
        "to",
        "from",
        "messageID",
        "sentTime",
        "security",
        "senderSoftware",
        "testMessage",
        "tertiaryIdentifier"
})
public class Header {

    @XmlElement(name = "To", required = true)
    protected String to;
    @XmlElement(name = "From", required = true)
    protected String from;
    @XmlElement(name = "MessageID", required = true)
    protected String messageID;
    @XmlElement(name = "SentTime", required = true)
    protected String sentTime;
    @XmlElement(name = "Security")
    protected Security security;
    @XmlElement(name = "SenderSoftware", required = true)
    protected SenderSoftware senderSoftware;
    @XmlElement(name = "TestMessage")
    protected String testMessage;
    @XmlElement(name = "TertiaryIdentifier")
    protected String tertiaryIdentifier;

    public String getTo() {
        return to;
    }

    public void setTo(String value) {
        this.to = value;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String value) {
        this.from = value;
    }

    public String getMessageID() {
        return messageID;
    }

    public void setMessageID(String value) {
        this.messageID = value;
    }

    public String getSentTime() {
        return sentTime;
    }

    public void setSentTime(String value) {
        this.sentTime = value;
    }

    public Security getSecurity() {
        return security;
    }

    public void setSecurity(Security value) {
        this.security = value;
    }

    public SenderSoftware getSenderSoftware() {
        return senderSoftware;
    }

    public void setSenderSoftware(SenderSoftware value) {
        this.senderSoftware = value;
    }

    public String getTestMessage() {
        return testMessage;
    }

    public void setTestMessage(String value) {
        this.testMessage = value;
    }

    public String getTertiaryIdentifier() {
        return tertiaryIdentifier;
    }

    public void setTertiaryIdentifier(String value) {
        this.tertiaryIdentifier = value;
    }

}
