package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.EMAIL_EXIST_MESSAGE;

public class EmailAlreadyExistException extends RuntimeException {
    public EmailAlreadyExistException() {
        super(EMAIL_EXIST_MESSAGE);
    }
}
