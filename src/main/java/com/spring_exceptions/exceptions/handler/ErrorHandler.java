package com.spring_exceptions.exceptions.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;

import org.springframework.web.bind.annotation.RestControllerAdvice;




@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<String> handlerArithmeticException(ArithmeticException e){
        return new ResponseEntity<>("Error: Division por 0 no permitida",
        HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<String> handlerNumberFormat(NumberFormatException e){
        return new ResponseEntity<>("Error: valor ingresado no valido, debe ser numerico",
        HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handlerNullPointer(NullPointerException e){
        return new ResponseEntity<>("Error: valor de variable nulo",
        HttpStatus.INTERNAL_SERVER_ERROR);
    }

}

