package com.rvcoder.spring_security_jwt.controller;

import com.rvcoder.spring_security_jwt.dto.UserDetailsLogInDto;
import com.rvcoder.spring_security_jwt.dto.UserDetailsRegisterDto;
import com.rvcoder.spring_security_jwt.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserDetailsRegisterDto userDetailsRegisterDto) {
        return userService.userRegistration(userDetailsRegisterDto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserDetailsLogInDto userDetailsLogInDto) {
        return userService.userLogIn(userDetailsLogInDto);
    }

}
