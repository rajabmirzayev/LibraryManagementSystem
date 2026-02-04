package com.library.librarymanagementsystem.exception;

import static com.library.librarymanagementsystem.util.constant.Constant.RESERVATION_NOT_FOUND_MSG;

public class ReservationNotFoundException extends RuntimeException {
    public ReservationNotFoundException() {
        super(RESERVATION_NOT_FOUND_MSG);
    }
}
