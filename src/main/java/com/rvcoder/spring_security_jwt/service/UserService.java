package com.rvcoder.spring_security_jwt.service;

import com.rvcoder.spring_security_jwt.dto.UserDetailsLogInDto;
import com.rvcoder.spring_security_jwt.dto.UserDetailsRegisterDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {

    ResponseEntity<String> userRegistration(UserDetailsRegisterDto userDetailsRegisterDto);
    ResponseEntity<String> userLogIn(UserDetailsLogInDto userDetailsLogInDto);
    ResponseEntity<List<UserDetailsRegisterDto>> viewAllLUsers();
    ResponseEntity<String> deleteUser(int userId);
    ResponseEntity<UserDetailsRegisterDto> getUserById(int userId);
}
