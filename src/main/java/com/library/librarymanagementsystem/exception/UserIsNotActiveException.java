package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.USER_NOT_ACTIVE_MSG;

public class UserIsNotActiveException extends RuntimeException {
    public UserIsNotActiveException() {
        super(USER_NOT_ACTIVE_MSG);
    }
}
