package com.devlab.reservationservice.application.port.out;

import com.devlab.reservationservice.domain.event.ReservationCreated;

public interface PublishReservationCreatedPort {
    void publish(ReservationCreated event);
}
