package com.devlab.reservationservice.application.port.out;

import com.devlab.reservationservice.domain.model.Reservation;

public interface SaveReservationPort {
    Reservation save(Reservation reservation);
}
