package com.library.librarymanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiResponse<T> {
    boolean success;
    String errorCode;
    String message;
    T data;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message("successfully completed!")
                .errorCode(null)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> validationError(T data) {
        return ApiResponse.<T>builder()
                .success(false)
                .message("validation error!")
                .errorCode("VLT_001")
                .data(data)
                .build();
    }
}
