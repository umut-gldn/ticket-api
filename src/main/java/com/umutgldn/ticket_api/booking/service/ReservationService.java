package com.umutgldn.ticket_api.booking.service;

import com.umutgldn.ticket_api.booking.config.ReservationProperties;
import com.umutgldn.ticket_api.booking.entity.Reservation;
import com.umutgldn.ticket_api.booking.exception.InvalidSeatSelectionException;
import com.umutgldn.ticket_api.booking.repository.ReservationRepository;
import com.umutgldn.ticket_api.catalog.service.EventService;
import com.umutgldn.ticket_api.catalog.service.SeatHoldService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final EventService  eventService;
    private final SeatHoldService  seatHoldService;
    private final ReservationProperties properties;
    private final Clock clock;

    @Transactional
    public Reservation reserve(Long userId, Long eventId, List<Long> seatIds) {
        List<Long> uniqueSeatIds=seatIds.stream().distinct().toList();
        if(uniqueSeatIds.isEmpty() || uniqueSeatIds.size() > properties.maxSeats()) {
            throw new InvalidSeatSelectionException(properties.maxSeats());
        }
        Instant now=clock.instant();
        eventService.requireOnSale(eventId,now);

        Reservation reservation=reservationRepository.save(
                Reservation.create(userId,eventId,now,properties.holdDuration()));
        seatHoldService.hold(eventId,uniqueSeatIds, reservation.getId(),reservation.getExpiresAt(),now);
        return reservation;
    }

}
