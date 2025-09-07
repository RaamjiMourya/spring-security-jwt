package com.rvcoder.spring_security_jwt.exception;

public class UserNotFoundException extends Exception{

  public UserNotFoundException(String errorMessage){
        super(errorMessage);
    }
}
