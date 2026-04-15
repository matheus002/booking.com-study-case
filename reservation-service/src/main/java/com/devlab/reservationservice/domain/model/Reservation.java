package com.devlab.reservationservice.domain.model;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public final class Reservation {

    private final UUID id;
    private final String userId;
    private final String propertyId;
    private final String roomType;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int guestCount;
    private final ReservationStatus status;

    private Reservation(
            UUID id,
            String userId,
            String propertyId,
            String roomType,
            LocalDate checkIn,
            LocalDate checkOut,
            int guestCount,
            ReservationStatus status
    ) {
        this.id = Objects.requireNonNull(id);
        this.userId = Objects.requireNonNull(userId);
        this.propertyId = Objects.requireNonNull(propertyId);
        this.roomType = Objects.requireNonNull(roomType);
        this.checkIn = Objects.requireNonNull(checkIn);
        this.checkOut = Objects.requireNonNull(checkOut);
        if (guestCount < 1) {
            throw new IllegalArgumentException("guestCount must be at least 1");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("checkOut must be after checkIn");
        }
        this.guestCount = guestCount;
        this.status = Objects.requireNonNull(status);
    }

    public static Reservation createPending(
            String userId,
            String propertyId,
            String roomType,
            LocalDate checkIn,
            LocalDate checkOut,
            int guestCount
    ) {
        return new Reservation(
                UUID.randomUUID(),
                userId,
                propertyId,
                roomType,
                checkIn,
                checkOut,
                guestCount,
                ReservationStatus.PENDING
        );
    }

    /**
     * Rehydrates an aggregate from persistence (infrastructure use).
     */
    public static Reservation reconstitute(
            UUID id,
            String userId,
            String propertyId,
            String roomType,
            LocalDate checkIn,
            LocalDate checkOut,
            int guestCount,
            ReservationStatus status
    ) {
        return new Reservation(id, userId, propertyId, roomType, checkIn, checkOut, guestCount, status);
    }

    public UUID getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getRoomType() {
        return roomType;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public ReservationStatus getStatus() {
        return status;
    }
}
