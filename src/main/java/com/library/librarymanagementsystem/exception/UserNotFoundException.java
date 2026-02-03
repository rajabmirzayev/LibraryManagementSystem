package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.USER_NOT_FOUND_MSG;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException() {
        super(USER_NOT_FOUND_MSG);
    }
}
