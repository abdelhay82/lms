package com.lms.progressservice.exception;

public class UserContentProgressNotFoundException extends RuntimeException{
    public UserContentProgressNotFoundException(Long id){
        super("User Content Progress Not Found Exception for id: " + id);
    }
}
