package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "MessageType", propOrder = {
        "header",
        "body"
})
@XmlRootElement(name = "Message")
public class Message {

    @XmlElement(name = "Header", required = true)
    protected Header header;
    @XmlElement(name = "Body", required = true)
    protected Body body;
    @XmlAttribute(name = "DatatypesVersion", required = true)
    protected String datatypesVersion;
    @XmlAttribute(name = "TransportVersion", required = true)
    protected String transportVersion;
    @XmlAttribute(name = "TransactionDomain", required = true)
    protected String transactionDomain;
    @XmlAttribute(name = "TransactionVersion", required = true)
    protected String transactionVersion;
    @XmlAttribute(name = "StructuresVersion", required = true)
    protected String structuresVersion;
    @XmlAttribute(name = "ECLVersion", required = true)
    protected String eclVersion;

    public Header getHeader() {
        return header;
    }

    public void setHeader(Header value) {
        this.header = value;
    }

    public Body getBody() {
        return body;
    }

    public void setBody(Body value) {
        this.body = value;
    }

    public String getDatatypesVersion() {
        return datatypesVersion;
    }

    public void setDatatypesVersion(String value) {
        this.datatypesVersion = value;
    }

    public String getTransportVersion() {
        return transportVersion;
    }

    public void setTransportVersion(String value) {
        this.transportVersion = value;
    }

    public String getTransactionDomain() {
        return transactionDomain;
    }

    public void setTransactionDomain(String value) {
        this.transactionDomain = value;
    }

    public String getTransactionVersion() {
        return transactionVersion;
    }

    public void setTransactionVersion(String value) {
        this.transactionVersion = value;
    }

    public String getStructuresVersion() {
        return structuresVersion;
    }

    public void setStructuresVersion(String value) {
        this.structuresVersion = value;
    }

    public String getECLVersion() {
        return eclVersion;
    }

    public void setECLVersion(String value) {
        this.eclVersion = value;
    }

}
