package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.PHONE_NUMBER_EXIST_MESSAGE;

public class PhoneNumberAlreadyExistException extends RuntimeException {
    public PhoneNumberAlreadyExistException() {
        super(PHONE_NUMBER_EXIST_MESSAGE);
    }
}
