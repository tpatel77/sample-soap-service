package com.example.demo.exception;

/**
 * Custom exception for SOAP processing errors
 */
public class SoapProcessingException extends RuntimeException {

    private final String errorCode;

    public SoapProcessingException(String message) {
        super(message);
        this.errorCode = "SOAP_ERROR";
    }

    public SoapProcessingException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public SoapProcessingException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "SOAP_ERROR";
    }

    public SoapProcessingException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
