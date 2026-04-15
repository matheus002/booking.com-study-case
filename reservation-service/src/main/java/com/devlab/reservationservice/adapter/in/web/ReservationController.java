package com.devlab.reservationservice.adapter.in.web;

import com.devlab.reservationservice.adapter.in.web.dto.CreateReservationRequest;
import com.devlab.reservationservice.adapter.in.web.dto.CreateReservationResponse;
import com.devlab.reservationservice.application.command.CreateReservationCommand;
import com.devlab.reservationservice.application.port.in.CreateReservationUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final CreateReservationUseCase createReservationUseCase;

    public ReservationController(CreateReservationUseCase createReservationUseCase) {
        this.createReservationUseCase = createReservationUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateReservationResponse createReservation(@Valid @RequestBody CreateReservationRequest request) {
        var command = new CreateReservationCommand(
                request.getUserId(),
                request.getPropertyId(),
                request.getRoomType(),
                request.getCheckIn(),
                request.getCheckOut(),
                request.getGuestCount()
        );
        var result = createReservationUseCase.create(command);
        return new CreateReservationResponse(result.id(), result.status());
    }
}
