package com.rvcoder.spring_security_jwt.service;

import com.rvcoder.spring_security_jwt.dto.LicenseDetailsDTO;

import java.util.List;

public interface LicenseDetailsService {

    LicenseDetailsDTO addNewLicense(LicenseDetailsDTO licenseDetailsDTO);

    LicenseDetailsDTO findLicenseById(int licenseID);

    LicenseDetailsDTO updateLicenseById(int licenseID, LicenseDetailsDTO licenseDetailsDTO);

    void deleteLicenseById(int licenseID);

    List<LicenseDetailsDTO> getAllLicense();

}
