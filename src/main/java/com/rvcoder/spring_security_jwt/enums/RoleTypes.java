package com.rvcoder.spring_security_jwt.enums;

import lombok.Getter;

@Getter
public enum RoleTypes {
    ADMIN("ADMIN"),
    USER("USER");

    final String displayName;
    RoleTypes(String displayName) {
        this.displayName=displayName;
    }

    // Sanitize and handle errors in valueOf
    public static RoleTypes fromString(String role) {
        // Basic input sanitization - converting to uppercase and trimming whitespace
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Role cannot be null or empty");
        }

        String sanitizedRole = role.trim().toUpperCase();

        try {
            // Convert sanitized string to enum
            return RoleTypes.valueOf(sanitizedRole);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid role: " + sanitizedRole);
        }
    }
}
