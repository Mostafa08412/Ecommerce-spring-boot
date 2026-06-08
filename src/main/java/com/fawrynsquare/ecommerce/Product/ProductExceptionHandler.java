package com.fawrynsquare.ecommerce.Product;


import com.fawrynsquare.ecommerce.common.ApiResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
@Order(1)
@RestControllerAdvice(assignableTypes = { ProductsController.class})
public class ProductExceptionHandler {




    @ExceptionHandler(value = ProductException.NotFound.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound (ProductException.NotFound ex) {

    ApiResponse<Void> response = ApiResponse.<Void>builder()
                            .message(ex.getMessage())
                            .errorCode("PRODUCT_NOT_FOUND")
                            .statusCode("404")
                            .isSuccess(false)
                            .build();

    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }

    @ExceptionHandler(value = ProductException.Exists.class)
    public ResponseEntity<ApiResponse<Void>> handleExists (ProductException.Exists ex) {

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .message(ex.getMessage())
                .errorCode("PRODUCT_EXISTS")
                .statusCode("409")
                .isSuccess(false)
                .build();

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);


    }


    @ExceptionHandler(value = ProductException.InsufficientStock.class)
    public ResponseEntity<ApiResponse<Void>> handleInsufficientStock (ProductException.InsufficientStock ex) {

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .message(ex.getMessage())
                .errorCode("PRODUCT_INSUFFICIENT_STOCK")
                .statusCode("422")
                .isSuccess(false)
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);

    }


    @ExceptionHandler(value = ProductException.InvalidPrice.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidPrice (ProductException.InvalidPrice ex) {

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .message(ex.getMessage())
                .errorCode("VALIDATION_ERROR")
                .statusCode("400")
                .isSuccess(false)
                .build();

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_CONTENT);

    }

}
