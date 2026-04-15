package com.devlab.reservationservice.application.port.in;

import com.devlab.reservationservice.application.command.CreateReservationCommand;
import com.devlab.reservationservice.application.result.ReservationCreatedResult;

public interface CreateReservationUseCase {
    ReservationCreatedResult create(CreateReservationCommand command);
}
