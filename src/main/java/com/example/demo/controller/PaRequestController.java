package com.example.demo.controller;

import com.example.demo.client.SoapClient;
import com.example.demo.model.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PaRequestController {

    private final SoapClient soapClient;

    @Value("${soap.service.url:http://localhost:8080/ws}")
    private String soapServiceUrl;

    @Autowired
    public PaRequestController(SoapClient soapClient) {
        this.soapClient = soapClient;
    }

    @PostMapping("/pa-initiation")
    public ResponseEntity<Message> sendPaInitiation(@RequestBody Message request) {
        // In a real scenario, you might construct the Message here based on a simpler
        // DTO
        // For this sample, we accept the full Message object as JSON (or XML if
        // configured)

        // Ensure the request has the necessary structure if needed, or just pass it
        // through

        Message response = soapClient.sendPaInitiationRequest(soapServiceUrl, request);
        return ResponseEntity.ok(response);
    }
}
