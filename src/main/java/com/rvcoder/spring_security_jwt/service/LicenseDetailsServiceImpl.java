package com.rvcoder.spring_security_jwt.service;

import com.rvcoder.spring_security_jwt.dto.LicenseDetailsDTO;
import com.rvcoder.spring_security_jwt.entity.LicenseDetails;
import com.rvcoder.spring_security_jwt.exception.ResourceNotFoundException;
import com.rvcoder.spring_security_jwt.repository.LicenseDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LicenseDetailsServiceImpl implements LicenseDetailsService{
    private static final Logger LOGGER = LoggerFactory.getLogger(LicenseDetailsServiceImpl.class);

    private final LicenseDetailsRepository licenseDetailsRepository;

    @Override
    public LicenseDetailsDTO addNewLicense(LicenseDetailsDTO licenseDetailsDTO) {
        LOGGER.info("Adding new License : {}", licenseDetailsDTO.emailAddress());
        LicenseDetails licenseDetails = mapToEntity(licenseDetailsDTO);
        LicenseDetails savedLicenseDetails = licenseDetailsRepository.save(licenseDetails);

        return mapToDTO(savedLicenseDetails);
    }

    @Override
    public LicenseDetailsDTO findLicenseById(int licenseID) {
        LOGGER.info("Fetching License with licenseID: {}", licenseID);
        LicenseDetails licenseDetails = licenseDetailsRepository.findById(licenseID)
                .orElseThrow(() -> new ResourceNotFoundException("License Details", "licenseID", licenseID));

        return mapToDTO(licenseDetails);
    }

    @Override
    public LicenseDetailsDTO updateLicenseById(int licenseID, LicenseDetailsDTO licenseDetailsDTO) {
        LOGGER.info("Updating License with id: {}", licenseID);
        LicenseDetails licenseDetails = licenseDetailsRepository.findById(licenseID)
                .orElseThrow(() -> new ResourceNotFoundException("License", "licenseID", licenseID));

        LicenseDetails savedUserDetails = licenseDetailsRepository.save(licenseDetails);

        return mapToDTO(savedUserDetails);
    }

    @Override
    public void deleteLicenseById(int licenseID) {
        LOGGER.info("Deleting user with id: {}", licenseID);
        LicenseDetails licenseDetails = licenseDetailsRepository.findById(licenseID)
                .orElseThrow(() -> new ResourceNotFoundException("License", "id", licenseID));
        licenseDetailsRepository.delete(licenseDetails);
    }

    @Override
    public List<LicenseDetailsDTO> getAllLicense() {
        LOGGER.info("Fetching all users");
        return licenseDetailsRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private LicenseDetailsDTO mapToDTO(LicenseDetails licenseDetails) {
        return new LicenseDetailsDTO(
                licenseDetails.getFirstName(),
                licenseDetails.getLastName(),
                licenseDetails.getApplicationName(),
                licenseDetails.getModelDetails(),
                licenseDetails.getBrandDetails(),
                licenseDetails.getCompanyName(),
                licenseDetails.getEmailAddress(),
                licenseDetails.getPhoneNumber(),
                licenseDetails.getSubscriptionStarted(),
                licenseDetails.getSubscriptionEnded(),
                licenseDetails.getSubscribedYears()
        );
    }

    private LicenseDetails mapToEntity(LicenseDetailsDTO licenseDetailsDTO) {
        LicenseDetails licenseDetails = new LicenseDetails();
        licenseDetails.setFirstName(licenseDetailsDTO.firstName());
        licenseDetails.setLastName(licenseDetailsDTO.lastName());
        licenseDetails.setApplicationName(licenseDetailsDTO.applicationName());
        licenseDetails.setCompanyName(licenseDetailsDTO.companyName());
        licenseDetails.setBrandDetails(licenseDetailsDTO.brandDetails());
        licenseDetails.setModelDetails(licenseDetailsDTO.modelDetails());
        licenseDetails.setEmailAddress(licenseDetailsDTO.emailAddress());
        licenseDetails.setPhoneNumber(licenseDetailsDTO.phoneNumber());
        licenseDetails.setSubscriptionStarted(LocalDate.now());
        licenseDetails.setSubscriptionEnded(licenseDetailsDTO.subscriptionEnded());
        licenseDetails.setSubscribedYears(licenseDetailsDTO.subscribedYears());
        return licenseDetails;
    }

}
