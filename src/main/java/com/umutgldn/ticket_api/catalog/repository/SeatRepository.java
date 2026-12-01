package com.umutgldn.ticket_api.catalog.repository;

import com.umutgldn.ticket_api.catalog.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
