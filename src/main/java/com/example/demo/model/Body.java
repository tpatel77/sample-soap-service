package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BodyType", propOrder = {
        "paInitiationRequest",
        "paInitiationResponse",
        "status"
})
public class Body {

    @XmlElement(name = "PAInitiationRequest")
    protected PAInitiationRequest paInitiationRequest;

    @XmlElement(name = "PAInitiationResponse")
    protected PAInitiationResponse paInitiationResponse;

    @XmlElement(name = "Status")
    protected Status status;

    public PAInitiationRequest getPAInitiationRequest() {
        return paInitiationRequest;
    }

    public void setPAInitiationRequest(PAInitiationRequest value) {
        this.paInitiationRequest = value;
    }

    public PAInitiationResponse getPAInitiationResponse() {
        return paInitiationResponse;
    }

    public void setPAInitiationResponse(PAInitiationResponse value) {
        this.paInitiationResponse = value;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status value) {
        this.status = value;
    }

}
