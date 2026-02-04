package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.USERNAME_EXIST_MSG;

public class UsernameAlreadyExistException extends RuntimeException{
    public UsernameAlreadyExistException() {
        super(USERNAME_EXIST_MSG);
    }
}
