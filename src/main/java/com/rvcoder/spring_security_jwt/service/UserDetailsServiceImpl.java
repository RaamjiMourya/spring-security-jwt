package com.rvcoder.spring_security_jwt.service;

import com.rvcoder.spring_security_jwt.dto.UserDetailsLogInDto;
import com.rvcoder.spring_security_jwt.dto.UserDetailsRegisterDto;
import com.rvcoder.spring_security_jwt.entity.UserDetailsEntity;
import com.rvcoder.spring_security_jwt.enums.RoleTypes;
import com.rvcoder.spring_security_jwt.exception.UserNotFoundException;
import com.rvcoder.spring_security_jwt.repository.UserDetailsRepository;
import com.rvcoder.spring_security_jwt.utility.JWTService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserDetailsServiceImpl implements UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserDetailsServiceImpl.class);
    private final UserDetailsRepository userDetailsRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    @Override
    public ResponseEntity<String> userRegistration(UserDetailsRegisterDto userDetailsRegisterDto) {
        LOGGER.info("Registering new user with email: {}", userDetailsRegisterDto.email());

        if (userDetailsRepository.existsByEmail(userDetailsRegisterDto.email())) {
            LOGGER.warn("Attempt to register with an existing email: {}", userDetailsRegisterDto.email());
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Email is already in use.");
        }

        LOGGER.info("Registering new user with email: {}", userDetailsRegisterDto);
        UserDetailsEntity userDetailsEntity = mapToEntity(userDetailsRegisterDto);
        userDetailsEntity.setUserPassword(passwordEncoder.encode(userDetailsRegisterDto.userPassword()));
        userDetailsRepository.save(userDetailsEntity);
        LOGGER.info("User registered successfully with email: {}", userDetailsRegisterDto.email());
        // Generate verification token
        String token = jwtService.generateToken(userDetailsRegisterDto.email());
        return new ResponseEntity<>(token, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<String> userLogIn(UserDetailsLogInDto userDetailsLogInDto) {
        LOGGER.info("Attempting login for email: {}", userDetailsLogInDto.email());
        UserDetailsEntity userEntity = userDetailsRepository.findByUserName(userDetailsLogInDto.email());
        if (userDetailsLogInDto.email() == null || userDetailsLogInDto.email().isBlank()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }
        if (!passwordEncoder.matches(userDetailsLogInDto.userPassword(), userEntity.getPassword())) {
            LOGGER.warn("Invalid credentials for email: {}", userDetailsLogInDto.email());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials.");
        }
        LOGGER.info("Login successful for email: {}", userDetailsLogInDto.email());
        return new ResponseEntity<>("Login successful for email: " + userDetailsLogInDto.email(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<UserDetailsRegisterDto>> viewAllLUsers() {

        List<UserDetailsEntity> userEntityDTOList = userDetailsRepository.findAll();
        if (userEntityDTOList.isEmpty()) {
            return new ResponseEntity<>(Collections.emptyList(), HttpStatus.NOT_FOUND);
        }
        List<UserDetailsRegisterDto> listOfUsers = convertUserEntitiesToDTO(userEntityDTOList);
        return new ResponseEntity<>(listOfUsers, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<String> deleteUser(int userId) {
        try {
            UserDetailsEntity userEntity = userDetailsRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User Not Found"));
            userDetailsRepository.delete(userEntity);
        } catch (UserNotFoundException e) {
            extracted(userId, e);
        }
        return new ResponseEntity<>("User deleted Successfully of ID: " + userId, HttpStatus.OK);
    }

    private static void extracted(int userId, UserNotFoundException e) {
        LOGGER.debug("User not found with givenID: {}, error was {}" , userId, e.getMessage());
    }

    @Override
    public ResponseEntity<UserDetailsRegisterDto> getUserById(int userId) {
        UserDetailsEntity userEntity = new UserDetailsEntity();
        try {
            userEntity = userDetailsRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User Not Found"));
        } catch (UserNotFoundException e) {
            extracted(userId, e);
        }
        return new ResponseEntity<>(convertUserEntitiesToDTO(userEntity),HttpStatus.FOUND);
    }

    private UserDetailsEntity mapToEntity(UserDetailsRegisterDto userDetailsRegisterDto) {
        UserDetailsEntity userDetailsEntity = new UserDetailsEntity();
        userDetailsEntity.setUserName(userDetailsRegisterDto.userName());
        userDetailsEntity.setEmail(userDetailsRegisterDto.email());
        userDetailsEntity.setUserPassword(userDetailsRegisterDto.userPassword());
        userDetailsEntity.setPhoneNumber(userDetailsRegisterDto.phoneNumber());
        userDetailsEntity.setRoleTypes(RoleTypes.fromString(userDetailsRegisterDto.roleTypes().toString()));
        return userDetailsEntity;
    }

    private UserDetailsRegisterDto convertUserEntitiesToDTO(UserDetailsEntity userDetails) {
        return new UserDetailsRegisterDto(userDetails.getUsername(),userDetails.getEmail(), userDetails.getPassword(),userDetails.getPhoneNumber(),userDetails.getRoleTypes());
    }

    private List<UserDetailsRegisterDto> convertUserEntitiesToDTO(List<UserDetailsEntity> listOfUsers) {
        return listOfUsers.stream()
                .map(entity ->
                        new UserDetailsRegisterDto(
                                entity.getUsername(),
                                entity.getEmail(),
                                entity.getPassword(),
                                entity.getPhoneNumber(),
                                entity.getRoleTypes()
                             ))
                .collect(Collectors.toList());
    }
}
