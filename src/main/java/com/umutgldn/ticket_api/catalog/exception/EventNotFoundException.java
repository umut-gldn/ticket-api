package com.umutgldn.ticket_api.catalog.exception;

import com.umutgldn.ticket_api.shared.exception.NotFoundException;

public class EventNotFoundException extends NotFoundException {
    public EventNotFoundException(Long eventId) {
        super("EVENT_NOT_FOUND", "Event not found: " + eventId);
    }
}
