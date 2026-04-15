package com.devlab.reservationservice.application.command;

import java.time.LocalDate;

public record CreateReservationCommand(
        String userId,
        String propertyId,
        String roomType,
        LocalDate checkIn,
        LocalDate checkOut,
        int guestCount
) {}
