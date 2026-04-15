package com.devlab.reservationservice.application.service;

import com.devlab.reservationservice.application.command.CreateReservationCommand;
import com.devlab.reservationservice.application.port.in.CreateReservationUseCase;
import com.devlab.reservationservice.application.port.out.PublishReservationCreatedPort;
import com.devlab.reservationservice.application.port.out.SaveReservationPort;
import com.devlab.reservationservice.application.result.ReservationCreatedResult;
import com.devlab.reservationservice.domain.event.ReservationCreated;
import com.devlab.reservationservice.domain.model.Reservation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateReservationService implements CreateReservationUseCase {

    private final SaveReservationPort saveReservationPort;
    private final PublishReservationCreatedPort publishReservationCreatedPort;

    public CreateReservationService(
            SaveReservationPort saveReservationPort,
            PublishReservationCreatedPort publishReservationCreatedPort
    ) {
        this.saveReservationPort = saveReservationPort;
        this.publishReservationCreatedPort = publishReservationCreatedPort;
    }

    @Override
    @Transactional
    public ReservationCreatedResult create(CreateReservationCommand command) {
        Reservation reservation = Reservation.createPending(
                command.userId(),
                command.propertyId(),
                command.roomType(),
                command.checkIn(),
                command.checkOut(),
                command.guestCount()
        );
        Reservation saved = saveReservationPort.save(reservation);
        publishReservationCreatedPort.publish(ReservationCreated.fromReservation(saved));
        return new ReservationCreatedResult(saved.getId(), saved.getStatus());
    }
}
