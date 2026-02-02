package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.BOOK_NOT_FOUND_MSG;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException() {
        super(BOOK_NOT_FOUND_MSG);
    }
}
