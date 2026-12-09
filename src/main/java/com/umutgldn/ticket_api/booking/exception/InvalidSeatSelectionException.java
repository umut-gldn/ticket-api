package com.umutgldn.ticket_api.booking.exception;

import com.umutgldn.ticket_api.shared.exception.BusinessRuleException;

public class InvalidSeatSelectionException extends BusinessRuleException {
    public InvalidSeatSelectionException(int maxSeats) {
        super("INVALID_SEAT_SELECTION", "Select between 1 and " + maxSeats + " seats");
    }
}
