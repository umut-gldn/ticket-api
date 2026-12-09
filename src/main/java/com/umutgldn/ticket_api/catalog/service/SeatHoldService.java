package com.umutgldn.ticket_api.catalog.service;

import com.umutgldn.ticket_api.catalog.exception.SeatNotAvailableException;
import com.umutgldn.ticket_api.catalog.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatHoldService {

    private final SeatRepository seatRepository;

    @Transactional(propagation = Propagation.MANDATORY)
    public void hold(Long eventId, List<Long> seatIds, Long reservationId, Instant expiresAt,Instant now) {
        List<Long> orderedSeatIds=seatIds.stream().sorted().toList();
        for(Long seatId:orderedSeatIds){
            int updated=seatRepository.hold(seatId,eventId,reservationId,expiresAt,now);
            if(updated==0){
                throw new SeatNotAvailableException(seatId);
            }
        }
    }
}

