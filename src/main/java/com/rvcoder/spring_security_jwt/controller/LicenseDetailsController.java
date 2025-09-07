package com.rvcoder.spring_security_jwt.controller;

import com.rvcoder.spring_security_jwt.dto.LicenseDetailsDTO;
import com.rvcoder.spring_security_jwt.service.LicenseDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class LicenseDetailsController {

    private final LicenseDetailsService licenseDetailsService;

    @PostMapping( "/addNewLicense")
    public ResponseEntity<LicenseDetailsDTO> addNewLicense(@Valid @RequestBody LicenseDetailsDTO licenseDetailsDTO) {
        return ResponseEntity.ok(licenseDetailsService.addNewLicense(licenseDetailsDTO));
    }

    @GetMapping("/getLicenseByID/{id}")
    public ResponseEntity<LicenseDetailsDTO> findLicenseByID(@PathVariable int id) {
        LicenseDetailsDTO license = licenseDetailsService.findLicenseById(id);
        if (license != null) {
            return ResponseEntity.ok(license);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping( "/updateLicenseByID/{id}")
    public ResponseEntity<LicenseDetailsDTO> updateUser(@PathVariable int id, @Valid @RequestBody LicenseDetailsDTO licenseDetailsDTO) {
        return ResponseEntity.ok(licenseDetailsService.updateLicenseById(id, licenseDetailsDTO));
    }

    @GetMapping( "/getAllLicenses")
    public ResponseEntity<List<LicenseDetailsDTO>> getAllUsers() {
        return ResponseEntity.ok(licenseDetailsService.getAllLicense());
    }

    @DeleteMapping("/deleteLicenseByID/{id}")
    public ResponseEntity<Void> deleteUserByID(@PathVariable int id) {
        licenseDetailsService.deleteLicenseById(id);
        return ResponseEntity.noContent().build();
    }
}
