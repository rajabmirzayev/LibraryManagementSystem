package com.library.librarymanagementsystem.dto;

import lombok.Builder;
import lombok.Getter;

import static com.library.librarymanagementsystem.util.constant.Constant.*;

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
                .errorCode(VALIDATION_ERROR_CODE)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> bookIsNotActive(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(BOOK_NOT_AVAILABLE_ERROR_CODE)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> bookNotFoundError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(BOOK_NOT_FOUND_ERROR_CODE)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> alreadyExistError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(USER_ALREADY_EXIST_ERROR_CODE)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> userIsNotActiveError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(USER_NOT_ACTIVE_ERROR_CODE)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> userNotFoundError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(USER_NOT_FOUND_ERROR_CODE)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> reservationNotFoundError(Exception exception) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(exception.getMessage())
                .errorCode(RESERVATION_NOT_FOUND_ERROR_CODE)
                .data(null)
                .build();
    }
}
