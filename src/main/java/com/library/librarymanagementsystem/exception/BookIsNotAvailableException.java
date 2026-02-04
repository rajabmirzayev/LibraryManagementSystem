package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.BOOK_NOT_AVAILABLE_MSG;

public class BookIsNotAvailableException extends RuntimeException {
    public BookIsNotAvailableException() {
        super(BOOK_NOT_AVAILABLE_MSG);
    }
}
