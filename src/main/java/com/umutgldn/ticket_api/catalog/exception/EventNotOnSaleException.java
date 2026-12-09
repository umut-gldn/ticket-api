package com.umutgldn.ticket_api.catalog.exception;

import com.umutgldn.ticket_api.shared.exception.BusinessRuleException;

public class EventNotOnSaleException extends BusinessRuleException {
    public EventNotOnSaleException(Long eventId) {
        super("EVENT_NOT_ON_SALE", "Event is not on sale: " + eventId);
    }
}
