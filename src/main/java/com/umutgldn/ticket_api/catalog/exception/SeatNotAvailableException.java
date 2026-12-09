package com.umutgldn.ticket_api.catalog.exception;

import com.umutgldn.ticket_api.shared.exception.ConflictException;

public class SeatNotAvailableException extends ConflictException {
    public SeatNotAvailableException(Long seatId) {
        super("SEAT_NOT_AVAILABLE", "Seat is not available: " + seatId);
    }
}
