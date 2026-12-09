package com.umutgldn.ticket_api.catalog.service;

import com.umutgldn.ticket_api.catalog.entity.Event;
import com.umutgldn.ticket_api.catalog.exception.EventNotFoundException;
import com.umutgldn.ticket_api.catalog.exception.EventNotOnSaleException;
import com.umutgldn.ticket_api.catalog.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public void requireOnSale(Long eventId, Instant now) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new EventNotFoundException(eventId));
        if (!event.isOnSale(now)) {
            throw new EventNotOnSaleException(eventId);
        }
    }
}
