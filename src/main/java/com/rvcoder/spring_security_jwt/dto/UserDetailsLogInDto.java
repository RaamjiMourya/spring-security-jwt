package com.rvcoder.spring_security_jwt.dto;

public record UserDetailsLogInDto(
        String email,
        String userPassword) {
}
