package com.fawrynsquare.ecommerce.common;

import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Order(2)
@RestControllerAdvice()
public class ValidationErrorHandler {


    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationError (MethodArgumentNotValidException ex){

        Map<String,String> validationErrors = new HashMap<String,String>();

        ex.getBindingResult().getAllErrors().forEach( (error) ->{

            String fieldName =  ((FieldError)error).getField();
            String message = error.getDefaultMessage();

            validationErrors.put(fieldName,message);

        });

        return new ResponseEntity<>(ApiResponse.failure("VALIDATION_ERROR","400","One or more validation errors occurred.", validationErrors), HttpStatus.BAD_REQUEST);

    }

}
