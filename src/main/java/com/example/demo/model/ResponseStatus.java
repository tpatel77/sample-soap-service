package com.example.demo.model;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResponseStatusType", propOrder = {
        "closed",
        "open"
})
public class ResponseStatus {

    @XmlElement(name = "Closed")
    protected Closed closed;

    @XmlElement(name = "Open")
    protected Open open;

    public Closed getClosed() {
        return closed;
    }

    public void setClosed(Closed value) {
        this.closed = value;
    }

    public Open getOpen() {
        return open;
    }

    public void setOpen(Open value) {
        this.open = value;
    }
}
