package com.library.librarymanagementsystem.exception;

import com.library.librarymanagementsystem.dto.ApiResponse;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> handleMethodArgumentNotValidException(Errors errors) {
        Map<String, String> errorMap = new HashMap<>();
        errors.getFieldErrors().forEach((fieldError) -> {
            errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
        });

        return ResponseEntity.badRequest()
                .body(ApiResponse.validationError(errorMap));
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> bookNotFoundException(BookNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.bookNotFoundError(exception));
    }

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> emailAlreadyExistException(EmailAlreadyExistException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.alreadyExistError(exception));
    }

    @ExceptionHandler(PhoneNumberAlreadyExistException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> phoneNumberAlreadyExistException(PhoneNumberAlreadyExistException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.alreadyExistError(exception));
    }

    @ExceptionHandler(UsernameAlreadyExistException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> usernameAlreadyExistException(UsernameAlreadyExistException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.alreadyExistError(exception));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> userNotFoundException(UserNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.userNotFoundError(exception));
    }

    @ExceptionHandler(UserIsNotActiveException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> userIsNotActiveException(UserIsNotActiveException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.userIsNotActiveError(exception));
    }

    @ExceptionHandler(BookIsNotAvailableException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> bookIsNotAvailableException(BookIsNotAvailableException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.bookIsNotActive(exception));
    }

    @ExceptionHandler(ReservationNotFoundException.class)
    public ResponseEntity<@NonNull ApiResponse<?>> reservationNotFoundException(ReservationNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.reservationNotFoundError(exception));
    }
}
