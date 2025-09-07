package com.rvcoder.spring_security_jwt.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.hibernate.annotations.NaturalId;

import java.time.LocalDate;

public record LicenseDetailsDTO(
        @Pattern(regexp = "^[A-Za-z]{2,30}$", message = """
                The first name must:
                - Contain only alphabets.
                - Minimum length should be 2 characters.
                - Maximum length should be 30 characters.
                """)
        String firstName,
        @Pattern(regexp = "^[A-Za-z]{2,30}$", message = """
                The last name must:
                - Contain only alphabets.
                - Minimum length should be 2 characters.
                - Maximum length should be 30 characters.
                """)
        String lastName,
        @Pattern(regexp = "^[A-Za-z ]{3,29}$", message = """
                The Application Name must:
                - Contain only alphabets.
                - Minimum length should be 3 characters.
                - Maximum length should be 29 characters.
                """)
        String applicationName,
        String modelDetails,
        String brandDetails,
        @Pattern(regexp = "^[A-Za-z ]{3,29}$", message = """
                The Company Name must:
                - Contain only alphabets.
                - Minimum length should be 3 characters.
                - Maximum length should be 29 characters.
                """)
        String companyName,
        @Email
        @NaturalId(mutable = true)
        String emailAddress,
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = """
                The phone number must:
                - Contain only digits.
                - Have a length of 10 to 15 digits.
                - May start with a '+'.""")
        String phoneNumber,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate subscriptionStarted,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
        LocalDate subscriptionEnded,
        @Min(value = 0, message = "Subscribed years cannot be less than 0.")
        @Max(value = 100, message = "Subscribed years cannot exceed 100.")
        int subscribedYears
) {
}
