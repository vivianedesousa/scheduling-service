package com.hospital.scheduling.handler;

import com.hospital.scheduling.dto.ErrorResponseDTO;
import com.hospital.scheduling.exception.AppointmentNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.http.converter.HttpMessageNotReadableException;

import org.springframework.web.bind.MethodArgumentNotValidException;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppointmentNotFoundException.class)
    public ResponseEntity<String> handlerAppointmentNotFound( AppointmentNotFoundException exception){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch( MethodArgumentTypeMismatchException ex){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("\"Invalid appointment id.\"");
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handlerNotValidException(MethodArgumentNotValidException erroException){
        String listMessageErros = "Validation error";
        if (erroException.getBindingResult().getFieldError() != null) {
            listMessageErros = erroException
                    .getBindingResult()
                    .getFieldError()
                    .getDefaultMessage();
        }
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponseDTO(listMessageErros));
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    // serve frontEnd + develop
    public ResponseEntity<String> handleJsonErrors(HttpMessageNotReadableException exception){
        return ResponseEntity
                .badRequest()
                .body(  "\"Invalid JSON format.Error while deserializing Json\"");
    }
}