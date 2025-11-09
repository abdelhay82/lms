package com.lms.progressservice.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(
            UserCourseProgressNotFoundException.class
            //UserContentProgressNotFoundException.class,
            //UserAssessmentProgressNotFoundException.class
    )
    public ResponseEntity<String> handlerProgressNotFoundException(RuntimeException ex){
        log.error("Progress not found: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
