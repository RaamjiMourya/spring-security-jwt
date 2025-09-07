package com.rvcoder.spring_security_jwt.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Valid
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "license_details")
public class LicenseDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "license_id")
    private int licenseID;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "application_name", nullable = false)
    private String applicationName;

    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Column(name = "model_details", nullable = false)
    private String modelDetails;

    @Column(name = "brand_details", nullable = false)
    private String brandDetails;

    @Column(name = "emailAddress", nullable = false)
    private String emailAddress;

    @Column(name = "phoneNumber", nullable = false)
    private String phoneNumber;

    @Column(name = "subscription_started", nullable = false, updatable = false)
    private LocalDate subscriptionStarted;

    @Column(name = "subscription_ended", nullable = false)
    private LocalDate subscriptionEnded;

    @Column(name = "subscribed_years", nullable = false)
    private int subscribedYears;
}
