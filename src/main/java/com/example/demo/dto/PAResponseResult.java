package com.example.demo.dto;

/**
 * DTO containing PAInitiationResponse processing result
 */
public class PAResponseResult {

    private String paReferenceId;
    private String paPriorityIndicator;
    private String responseType; // "OPEN" or "CLOSED"
    private String paCaseId; // Only for OPEN responses
    private String reasonCode; // Only for CLOSED responses
    private String paNote;
    private Integer questionCount; // Only for OPEN responses
    private String patientName;
    private String prescriberName;
    private String medicationDescription;

    public PAResponseResult() {
    }

    // Builder pattern for easier construction
    public static class Builder {
        private PAResponseResult result = new PAResponseResult();

        public Builder paReferenceId(String paReferenceId) {
            result.paReferenceId = paReferenceId;
            return this;
        }

        public Builder paPriorityIndicator(String paPriorityIndicator) {
            result.paPriorityIndicator = paPriorityIndicator;
            return this;
        }

        public Builder responseType(String responseType) {
            result.responseType = responseType;
            return this;
        }

        public Builder paCaseId(String paCaseId) {
            result.paCaseId = paCaseId;
            return this;
        }

        public Builder reasonCode(String reasonCode) {
            result.reasonCode = reasonCode;
            return this;
        }

        public Builder paNote(String paNote) {
            result.paNote = paNote;
            return this;
        }

        public Builder questionCount(Integer questionCount) {
            result.questionCount = questionCount;
            return this;
        }

        public Builder patientName(String patientName) {
            result.patientName = patientName;
            return this;
        }

        public Builder prescriberName(String prescriberName) {
            result.prescriberName = prescriberName;
            return this;
        }

        public Builder medicationDescription(String medicationDescription) {
            result.medicationDescription = medicationDescription;
            return this;
        }

        public PAResponseResult build() {
            return result;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // Getters and Setters
    public String getPaReferenceId() {
        return paReferenceId;
    }

    public void setPaReferenceId(String paReferenceId) {
        this.paReferenceId = paReferenceId;
    }

    public String getPaPriorityIndicator() {
        return paPriorityIndicator;
    }

    public void setPaPriorityIndicator(String paPriorityIndicator) {
        this.paPriorityIndicator = paPriorityIndicator;
    }

    public String getResponseType() {
        return responseType;
    }

    public void setResponseType(String responseType) {
        this.responseType = responseType;
    }

    public String getPaCaseId() {
        return paCaseId;
    }

    public void setPaCaseId(String paCaseId) {
        this.paCaseId = paCaseId;
    }

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
    }

    public String getPaNote() {
        return paNote;
    }

    public void setPaNote(String paNote) {
        this.paNote = paNote;
    }

    public Integer getQuestionCount() {
        return questionCount;
    }

    public void setQuestionCount(Integer questionCount) {
        this.questionCount = questionCount;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPrescriberName() {
        return prescriberName;
    }

    public void setPrescriberName(String prescriberName) {
        this.prescriberName = prescriberName;
    }

    public String getMedicationDescription() {
        return medicationDescription;
    }

    public void setMedicationDescription(String medicationDescription) {
        this.medicationDescription = medicationDescription;
    }
}
