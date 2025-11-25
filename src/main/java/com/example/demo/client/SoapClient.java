package com.example.demo.client;

import com.example.demo.model.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

@Service
public class SoapClient {

    private final WebServiceTemplate webServiceTemplate;

    @Autowired
    public SoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    public Message sendPaInitiationRequest(String url, Message request) {
        // Send the request and receive the response
        // The cast assumes the response is also of type Message
        return (Message) webServiceTemplate.marshalSendAndReceive(url, request);
    }
}
