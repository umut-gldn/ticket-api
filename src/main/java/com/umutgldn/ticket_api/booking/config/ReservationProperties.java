package com.umutgldn.ticket_api.booking.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

@Validated
@ConfigurationProperties(prefix = "ticket.reservation")
public record ReservationProperties(
        @NotNull Duration holdDuration,
        @Min(1) int maxSeats
) {
}
