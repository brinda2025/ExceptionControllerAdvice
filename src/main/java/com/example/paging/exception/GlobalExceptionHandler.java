package com.example.paging.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class tgGlobalExceptionHandler {

    @ExceptionHandler(ApplicantNotFoundException.class)
    public ResponseEntity<?> handleApplicantNotFoundException(ApplicantNotFoundException exception){
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(),exception.getMessage(),"Applicant not found");
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
}
