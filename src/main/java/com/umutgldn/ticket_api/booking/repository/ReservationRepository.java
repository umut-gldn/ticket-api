package com.umutgldn.ticket_api.booking.repository;

import com.umutgldn.ticket_api.booking.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
