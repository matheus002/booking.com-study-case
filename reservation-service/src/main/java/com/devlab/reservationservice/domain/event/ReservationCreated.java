package com.devlab.reservationservice.domain.event;

import com.devlab.reservationservice.domain.model.Reservation;

import java.time.Instant;
import java.util.UUID;

/**
 * Domain event emitted after a reservation is persisted (published after transaction commit).
 */
public record ReservationCreated(
        UUID reservationId,
        String userId,
        String propertyId,
        String roomType,
        Instant occurredAt
) {
    public static ReservationCreated fromReservation(Reservation reservation) {
        return new ReservationCreated(
                reservation.getId(),
                reservation.getUserId(),
                reservation.getPropertyId(),
                reservation.getRoomType(),
                Instant.now()
        );
    }
}
