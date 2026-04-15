package com.devlab.reservationservice.adapter.out.persistence;

import com.devlab.reservationservice.domain.model.ReservationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservations")
class ReservationJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String propertyId;

    @Column(nullable = false)
    private String roomType;

    @Column(nullable = false)
    private LocalDate checkIn;

    @Column(nullable = false)
    private LocalDate checkOut;

    @Column(nullable = false)
    private int guestCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    protected ReservationJpaEntity() {
    }

    ReservationJpaEntity(
            UUID id,
            String userId,
            String propertyId,
            String roomType,
            LocalDate checkIn,
            LocalDate checkOut,
            int guestCount,
            ReservationStatus status
    ) {
        this.id = id;
        this.userId = userId;
        this.propertyId = propertyId;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.guestCount = guestCount;
        this.status = status;
    }

    UUID getId() {
        return id;
    }

    String getUserId() {
        return userId;
    }

    String getPropertyId() {
        return propertyId;
    }

    String getRoomType() {
        return roomType;
    }

    LocalDate getCheckIn() {
        return checkIn;
    }

    LocalDate getCheckOut() {
        return checkOut;
    }

    int getGuestCount() {
        return guestCount;
    }

    ReservationStatus getStatus() {
        return status;
    }
}
