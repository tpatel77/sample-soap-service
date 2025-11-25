package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Simplified JSON DTO for PAInitiationRequest
 */
public class PAInitiationRequestDTO {

    @JsonProperty("paReferenceId")
    private String paReferenceId;

    @JsonProperty("paPriorityIndicator")
    private String paPriorityIndicator;

    @JsonProperty("benefitsCoordination")
    private BenefitsCoordinationDTO benefitsCoordination;

    @JsonProperty("patient")
    private PatientDTO patient;

    @JsonProperty("prescriber")
    private PrescriberDTO prescriber;

    @JsonProperty("medication")
    private MedicationDTO medication;

    // Nested DTOs
    public static class BenefitsCoordinationDTO {
        @JsonProperty("payerId")
        private String payerId;

        @JsonProperty("payerName")
        private String payerName;

        @JsonProperty("cardholderId")
        private String cardholderId;

        @JsonProperty("groupId")
        private String groupId;

        // Getters and Setters
        public String getPayerId() {
            return payerId;
        }

        public void setPayerId(String payerId) {
            this.payerId = payerId;
        }

        public String getPayerName() {
            return payerName;
        }

        public void setPayerName(String payerName) {
            this.payerName = payerName;
        }

        public String getCardholderId() {
            return cardholderId;
        }

        public void setCardholderId(String cardholderId) {
            this.cardholderId = cardholderId;
        }

        public String getGroupId() {
            return groupId;
        }

        public void setGroupId(String groupId) {
            this.groupId = groupId;
        }
    }

    public static class PatientDTO {
        @JsonProperty("firstName")
        private String firstName;

        @JsonProperty("lastName")
        private String lastName;

        @JsonProperty("dateOfBirth")
        private String dateOfBirth; // Format: YYYY-MM-DD

        @JsonProperty("gender")
        private String gender; // M, F, U

        @JsonProperty("address")
        private AddressDTO address;

        // Getters and Setters
        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getDateOfBirth() {
            return dateOfBirth;
        }

        public void setDateOfBirth(String dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
        }

        public String getGender() {
            return gender;
        }

        public void setGender(String gender) {
            this.gender = gender;
        }

        public AddressDTO getAddress() {
            return address;
        }

        public void setAddress(AddressDTO address) {
            this.address = address;
        }
    }

    public static class AddressDTO {
        @JsonProperty("addressLine1")
        private String addressLine1;

        @JsonProperty("city")
        private String city;

        @JsonProperty("state")
        private String state;

        @JsonProperty("postalCode")
        private String postalCode;

        // Getters and Setters
        public String getAddressLine1() {
            return addressLine1;
        }

        public void setAddressLine1(String addressLine1) {
            this.addressLine1 = addressLine1;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getState() {
            return state;
        }

        public void setState(String state) {
            this.state = state;
        }

        public String getPostalCode() {
            return postalCode;
        }

        public void setPostalCode(String postalCode) {
            this.postalCode = postalCode;
        }
    }

    public static class PrescriberDTO {
        @JsonProperty("npi")
        private String npi;

        @JsonProperty("firstName")
        private String firstName;

        @JsonProperty("lastName")
        private String lastName;

        @JsonProperty("phone")
        private String phone;

        @JsonProperty("fax")
        private String fax;

        @JsonProperty("address")
        private AddressDTO address;

        // Getters and Setters
        public String getNpi() {
            return npi;
        }

        public void setNpi(String npi) {
            this.npi = npi;
        }

        public String getFirstName() {
            return firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getFax() {
            return fax;
        }

        public void setFax(String fax) {
            this.fax = fax;
        }

        public AddressDTO getAddress() {
            return address;
        }

        public void setAddress(AddressDTO address) {
            this.address = address;
        }
    }

    public static class MedicationDTO {
        @JsonProperty("drugDescription")
        private String drugDescription;

        @JsonProperty("productCode")
        private String productCode;

        @JsonProperty("productCodeQualifier")
        private String productCodeQualifier; // Default: "ND" for NDC

        @JsonProperty("quantity")
        private String quantity;

        @JsonProperty("quantityUnit")
        private String quantityUnit; // Default: "C48542" for each

        @JsonProperty("daysSupply")
        private String daysSupply;

        @JsonProperty("substitutions")
        private String substitutions; // 0 or 1

        @JsonProperty("diagnosisCode")
        private String diagnosisCode;

        @JsonProperty("diagnosisQualifier")
        private String diagnosisQualifier; // Default: "ABF" for ICD-10

        @JsonProperty("diagnosisDescription")
        private String diagnosisDescription;

        // Getters and Setters
        public String getDrugDescription() {
            return drugDescription;
        }

        public void setDrugDescription(String drugDescription) {
            this.drugDescription = drugDescription;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public String getProductCodeQualifier() {
            return productCodeQualifier;
        }

        public void setProductCodeQualifier(String productCodeQualifier) {
            this.productCodeQualifier = productCodeQualifier;
        }

        public String getQuantity() {
            return quantity;
        }

        public void setQuantity(String quantity) {
            this.quantity = quantity;
        }

        public String getQuantityUnit() {
            return quantityUnit;
        }

        public void setQuantityUnit(String quantityUnit) {
            this.quantityUnit = quantityUnit;
        }

        public String getDaysSupply() {
            return daysSupply;
        }

        public void setDaysSupply(String daysSupply) {
            this.daysSupply = daysSupply;
        }

        public String getSubstitutions() {
            return substitutions;
        }

        public void setSubstitutions(String substitutions) {
            this.substitutions = substitutions;
        }

        public String getDiagnosisCode() {
            return diagnosisCode;
        }

        public void setDiagnosisCode(String diagnosisCode) {
            this.diagnosisCode = diagnosisCode;
        }

        public String getDiagnosisQualifier() {
            return diagnosisQualifier;
        }

        public void setDiagnosisQualifier(String diagnosisQualifier) {
            this.diagnosisQualifier = diagnosisQualifier;
        }

        public String getDiagnosisDescription() {
            return diagnosisDescription;
        }

        public void setDiagnosisDescription(String diagnosisDescription) {
            this.diagnosisDescription = diagnosisDescription;
        }
    }

    // Main getters and setters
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

    public BenefitsCoordinationDTO getBenefitsCoordination() {
        return benefitsCoordination;
    }

    public void setBenefitsCoordination(BenefitsCoordinationDTO benefitsCoordination) {
        this.benefitsCoordination = benefitsCoordination;
    }

    public PatientDTO getPatient() {
        return patient;
    }

    public void setPatient(PatientDTO patient) {
        this.patient = patient;
    }

    public PrescriberDTO getPrescriber() {
        return prescriber;
    }

    public void setPrescriber(PrescriberDTO prescriber) {
        this.prescriber = prescriber;
    }

    public MedicationDTO getMedication() {
        return medication;
    }

    public void setMedication(MedicationDTO medication) {
        this.medication = medication;
    }
}
