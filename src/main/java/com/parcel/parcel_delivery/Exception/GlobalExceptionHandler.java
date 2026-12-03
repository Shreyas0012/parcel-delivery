package com.parcel.parcel_delivery.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ParcelNotFoundException.class)
    public String handleException(ParcelNotFoundException ex) {
        return ex.getMessage();
    }
    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<String> handleItemException(ItemNotFoundException ex){
       return ResponseEntity
               .status(HttpStatus.NOT_FOUND)
               .body(ex.getMessage());
    }
    @ExceptionHandler(InvalidWeightException.class)
    public String handleweight(InvalidWeightException ex ){
        return ex.getMessage();
    }
}