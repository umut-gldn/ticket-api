package com.umutgldn.ticket_api.catalog.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "seat")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventId;
    private String section;
    private int rowNo;
    private int seatNo;
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    private Long reservationId;
    private Instant holdExpiresAt;

    public static Seat create(Long eventId, String section, int rowNo, int seatNo, BigDecimal price) {
        if(rowNo<=0 || seatNo <=0){
            throw new IllegalArgumentException("Row and seat numbers must be positive");
        }
        if(price.signum()<0){
            throw new IllegalArgumentException("Price cannot be negative");
        }
        Seat seat=new Seat();
        seat.eventId = eventId;
        seat.section = section;
        seat.rowNo = rowNo;
        seat.seatNo = seatNo;
        seat.price = price;
        seat.status=SeatStatus.AVAILABLE;
        return seat;
    }
}
