package com.example.demo.service;

import com.example.demo.dto.PAInitiationRequestDTO;
import com.example.demo.exception.SoapProcessingException;
import com.example.demo.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.UUID;

/**
 * Service to map JSON DTO to SOAP POJOs
 */
@Service
public class PARequestMappingService {

    private static final Logger logger = LoggerFactory.getLogger(PARequestMappingService.class);

    /**
     * Map JSON DTO to Message POJO for SOAP transmission
     */
    public Message mapToMessage(PAInitiationRequestDTO dto) {
        if (dto == null) {
            throw new SoapProcessingException("Request DTO cannot be null", "INVALID_INPUT");
        }

        logger.debug("Mapping PAInitiationRequestDTO to Message POJO");

        try {
            Message message = new Message();

            // Set message attributes
            message.setDatatypesVersion("20170715");
            message.setTransportVersion("20170715");
            message.setTransactionDomain("SCRIPT");
            message.setTransactionVersion("20170715");
            message.setStructuresVersion("20170715");
            message.setECLVersion("20170715");

            // Build header
            message.setHeader(buildHeader(dto));

            // Build body
            message.setBody(buildBody(dto));

            logger.info("Successfully mapped DTO to Message. PA Reference ID: {}", dto.getPaReferenceId());
            return message;

        } catch (Exception e) {
            logger.error("Failed to map DTO to Message", e);
            throw new SoapProcessingException("Failed to map request to SOAP message", "MAPPING_ERROR", e);
        }
    }

    private Header buildHeader(PAInitiationRequestDTO dto) {
        Header header = new Header();

        header.setTo("1099"); // Default - should be configurable
        header.setFrom("CMM"); // Default - should be configurable
        header.setMessageID(UUID.randomUUID().toString().replace("-", ""));
        header.setSentTime(ZonedDateTime.now().format(DateTimeFormatter.ISO_INSTANT));

        // Sender software
        SenderSoftware software = new SenderSoftware();
        software.setSenderSoftwareDeveloper("YourCompany");
        software.setSenderSoftwareProduct("PA System");
        software.setSenderSoftwareVersionRelease("1.0");
        header.setSenderSoftware(software);

        header.setTestMessage("1"); // Mark as test message

        return header;
    }

    private Body buildBody(PAInitiationRequestDTO dto) {
        Body body = new Body();

        PAInitiationRequest request = new PAInitiationRequest();

        // Basic fields
        request.setPAReferenceID(dto.getPaReferenceId());
        request.setPAPriorityIndicator(dto.getPaPriorityIndicator() != null ? dto.getPaPriorityIndicator() : "S");

        // Benefits Coordination
        if (dto.getBenefitsCoordination() != null) {
            request.getBenefitsCoordination().add(mapBenefitsCoordination(dto.getBenefitsCoordination()));
        }

        // Patient
        request.setPatient(mapPatient(dto.getPatient()));

        // Prescriber
        request.setPrescriber(mapPrescriber(dto.getPrescriber()));

        // Medication
        request.setMedicationPrescribed(mapMedication(dto.getMedication()));

        body.setPAInitiationRequest(request);
        return body;
    }

    private BenefitsCoordination mapBenefitsCoordination(PAInitiationRequestDTO.BenefitsCoordinationDTO dto) {
        BenefitsCoordination bc = new BenefitsCoordination();

        if (dto.getPayerId() != null) {
            PayerIdentification payerId = new PayerIdentification();
            payerId.setMutuallyDefined(dto.getPayerId());
            bc.setPayerIdentification(payerId);
        }

        bc.setPayerName(dto.getPayerName());
        bc.setCardholderID(dto.getCardholderId());
        bc.setGroupID(dto.getGroupId());

        return bc;
    }

    private Patient mapPatient(PAInitiationRequestDTO.PatientDTO dto) {
        if (dto == null) {
            throw new SoapProcessingException("Patient information is required", "MISSING_FIELDS");
        }

        Patient patient = new Patient();
        HumanPatient humanPatient = new HumanPatient();

        // Name
        Name name = new Name();
        name.setFirstName(dto.getFirstName());
        name.setLastName(dto.getLastName());
        humanPatient.setName(name);

        // Gender
        humanPatient.setGender(dto.getGender());

        // Date of Birth
        if (dto.getDateOfBirth() != null) {
            DateOfBirth dob = new DateOfBirth();
            dob.setDate(dto.getDateOfBirth());
            humanPatient.setDateOfBirth(dob);
        }

        // Address
        if (dto.getAddress() != null) {
            humanPatient.setAddress(mapAddress(dto.getAddress()));
        }

        patient.setHumanPatient(humanPatient);
        return patient;
    }

    private Prescriber mapPrescriber(PAInitiationRequestDTO.PrescriberDTO dto) {
        if (dto == null) {
            throw new SoapProcessingException("Prescriber information is required", "MISSING_FIELDS");
        }

        Prescriber prescriber = new Prescriber();
        NonVeterinarian nonVet = new NonVeterinarian();

        // Identification
        PrescriberIdentification identification = new PrescriberIdentification();
        identification.setNPI(dto.getNpi());
        nonVet.setIdentification(identification);

        // Name
        Name name = new Name();
        name.setFirstName(dto.getFirstName());
        name.setLastName(dto.getLastName());
        nonVet.setName(name);

        // Communication numbers
        if (dto.getPhone() != null) {
            CommunicationNumbers comm = new CommunicationNumbers();
            PrimaryTelephone phone = new PrimaryTelephone();
            phone.setNumber(dto.getPhone());
            comm.setPrimaryTelephone(phone);
            nonVet.setCommunicationNumbers(comm);
        }

        // Address
        if (dto.getAddress() != null) {
            nonVet.setAddress(mapAddress(dto.getAddress()));
        }

        prescriber.setNonVeterinarian(nonVet);
        return prescriber;
    }

    private MedicationPrescribed mapMedication(PAInitiationRequestDTO.MedicationDTO dto) {
        if (dto == null) {
            throw new SoapProcessingException("Medication information is required", "MISSING_FIELDS");
        }

        MedicationPrescribed med = new MedicationPrescribed();

        med.setDrugDescription(dto.getDrugDescription());

        // Drug coded
        if (dto.getProductCode() != null) {
            DrugCoded drugCoded = new DrugCoded();
            ProductCode productCode = new ProductCode();
            productCode.setCode(dto.getProductCode());
            productCode.setQualifier(dto.getProductCodeQualifier() != null ? dto.getProductCodeQualifier() : "ND");
            drugCoded.setProductCode(productCode);
            med.setDrugCoded(drugCoded);
        }

        // Quantity
        Quantity quantity = new Quantity();
        quantity.setValue(dto.getQuantity());
        QuantityUnitOfMeasure unit = new QuantityUnitOfMeasure();
        unit.setCode(dto.getQuantityUnit() != null ? dto.getQuantityUnit() : "C48542");
        quantity.setQuantityUnitOfMeasure(unit);
        med.setQuantity(quantity);

        med.setDaysSupply(dto.getDaysSupply());
        med.setSubstitutions(dto.getSubstitutions() != null ? dto.getSubstitutions() : "0");

        // Note: Diagnosis mapping omitted due to model complexity
        // Can be added based on actual Diagnosis POJO structure

        return med;
    }

    private Address mapAddress(PAInitiationRequestDTO.AddressDTO dto) {
        Address address = new Address();
        address.setAddressLine1(dto.getAddressLine1());
        address.setCity(dto.getCity());
        address.setStateProvince(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        return address;
    }
}
