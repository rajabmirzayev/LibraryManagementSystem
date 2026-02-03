package com.library.librarymanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;

import static com.library.librarymanagementsystem.util.constant.Constant.SUCCESS_MSG;
import static com.library.librarymanagementsystem.util.constant.Constant.VALIDATION_ERROR_MSG;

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
                .message(SUCCESS_MSG)
                .errorCode(null)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> validationError(T data) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(VALIDATION_ERROR_MSG)
                .errorCode("VLT_001")
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> bookNotFoundError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode("BK_004")
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> alreadyExistError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode("USR_001")
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> userNotFoundError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode("USR_004")
                .data(null)
                .build();
    }
}
