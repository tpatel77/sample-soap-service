package com.example.demo.dto;

/**
 * DTO for acknowledgment response
 */
public class AcknowledgmentResult {

    private boolean success;
    private String statusCode;
    private String messageId;
    private String relatesToMessageId;
    private String sentTime;
    private String errorMessage;

    public AcknowledgmentResult() {
    }

    public static AcknowledgmentResult success(String statusCode, String messageId, String relatesToMessageId,
            String sentTime) {
        AcknowledgmentResult result = new AcknowledgmentResult();
        result.success = true;
        result.statusCode = statusCode;
        result.messageId = messageId;
        result.relatesToMessageId = relatesToMessageId;
        result.sentTime = sentTime;
        return result;
    }

    public static AcknowledgmentResult error(String errorMessage) {
        AcknowledgmentResult result = new AcknowledgmentResult();
        result.success = false;
        result.errorMessage = errorMessage;
        return result;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getRelatesToMessageId() {
        return relatesToMessageId;
    }

    public void setRelatesToMessageId(String relatesToMessageId) {
        this.relatesToMessageId = relatesToMessageId;
    }

    public String getSentTime() {
        return sentTime;
    }

    public void setSentTime(String sentTime) {
        this.sentTime = sentTime;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
