package com.umutgldn.ticket_api.catalog.repository;

import com.umutgldn.ticket_api.catalog.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
