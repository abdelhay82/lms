package com.lms.progressservice.exception;

public class UserAssessmentProgressNotFoundException extends RuntimeException{
    public UserAssessmentProgressNotFoundException(Long id){
        super("User Assessment Progress Not FoundException for id: " + id);
    }
}
