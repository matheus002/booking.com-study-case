package com.devlab.reservationservice.adapter.in.web.dto;

import com.devlab.reservationservice.domain.model.ReservationStatus;

import java.util.UUID;

public record CreateReservationResponse(UUID id, ReservationStatus status) {}
