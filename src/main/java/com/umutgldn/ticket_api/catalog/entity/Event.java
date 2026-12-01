package com.umutgldn.ticket_api.catalog.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "event")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String venue;
    private Instant startsAt;
    private Instant salesOpenAt;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    private Instant createdAt;

    public static Event create(String name, String venue, Instant startsAt, Instant salesOpenAt, Instant now) {
        if (!salesOpenAt.isBefore(startsAt)) {
            throw new IllegalArgumentException("Sales must open before the event starts");
        }
        Event event = new Event();
        event.name = name;
        event.venue = venue;
        event.startsAt = startsAt;
        event.salesOpenAt = salesOpenAt;
        event.status=EventStatus.DRAFT;
        event.createdAt = now;
        return event;
    }

    public void publish(){
        this.status = EventStatus.PUBLISHED;
    }

    public boolean isOnSale(Instant now){
        return status==EventStatus.PUBLISHED && !now.isBefore(salesOpenAt);
    }

}
