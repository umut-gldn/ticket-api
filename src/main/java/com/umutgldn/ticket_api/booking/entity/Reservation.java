package com.umutgldn.ticket_api.booking.entity;

import com.umutgldn.ticket_api.catalog.entity.SeatStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.Instant;

@Entity
@Table(name = "reservation")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long eventId;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    private Instant expiresAt;
    private Instant createdAt;

    public static Reservation create(Long userId, Long eventId, Instant now, Duration holdDuration) {
        Reservation reservation = new Reservation();
        reservation.userId = userId;
        reservation.eventId = eventId;
        reservation.status = ReservationStatus.ACTIVE;
        reservation.expiresAt = now.plus(holdDuration);
        reservation.createdAt = now;
        return reservation;
    }

    public boolean isExpired(Instant now) {
        return !now.isBefore(expiresAt);
    }
}
