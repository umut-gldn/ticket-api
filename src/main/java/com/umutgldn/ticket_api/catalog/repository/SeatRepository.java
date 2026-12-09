package com.umutgldn.ticket_api.catalog.repository;

import com.umutgldn.ticket_api.catalog.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    @Modifying
    @Query(value = """
                          update seat 
                          set status = 'HELD',
                          reservation_id= :reservationId,
                          hold_expires_at= :expiresAt
                                      where id = :seatId
                                                  and event_id = :eventId
                                                              and (status= 'AVAILABLE'
                                                                          or (status = 'HELD' and hold_expires_at <= :now))  
            """,nativeQuery = true)
    int hold(Long seatId, Long eventId, Long reservationId, Instant expiresAt,Instant now );
}
