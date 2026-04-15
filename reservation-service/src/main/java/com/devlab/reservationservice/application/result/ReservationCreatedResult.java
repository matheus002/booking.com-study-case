package com.devlab.reservationservice.application.result;

import com.devlab.reservationservice.domain.model.ReservationStatus;

import java.util.UUID;

public record ReservationCreatedResult(UUID id, ReservationStatus status) {}
