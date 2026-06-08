package com.fawrynsquare.ecommerce.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
@Getter
@Setter
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private  T data;

    private  boolean isSuccess;

    private  String errorCode;

    private  String statusCode;

    private  String message;

    private  String instance;

    private  String traceId;

    private  Map<String,String> validationErrors;

    private  Map<String,String> meta;

    @Builder.Default
    private final LocalDateTime timestamp = LocalDateTime.now();


    public static <T> ApiResponse<T> success(T data, String statusCode, String message) {
        return ApiResponse.<T>builder()
                .isSuccess(true)
                .statusCode(statusCode)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String statusCode, String message) {
        return ApiResponse.<T>builder()
                .isSuccess(true)
                .statusCode(statusCode)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<T> failure(String errorCode, String statusCode, String message, Map<String, String> validationErrors) {
        return ApiResponse.<T>builder()
                .isSuccess(false)
                .errorCode(errorCode)
                .statusCode(statusCode)
                .message(message)
                .validationErrors(validationErrors)
                .build();
    }


}

