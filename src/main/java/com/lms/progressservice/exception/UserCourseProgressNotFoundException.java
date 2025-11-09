package com.lms.progressservice.exception;

public class UserCourseProgressNotFoundException extends RuntimeException{
    public UserCourseProgressNotFoundException(Long progressId){
        super("User course Progress not found Exception for this id: " + progressId);
    }
}
