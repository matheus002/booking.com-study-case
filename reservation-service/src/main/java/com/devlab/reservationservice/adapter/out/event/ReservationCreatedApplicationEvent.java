package com.devlab.reservationservice.adapter.out.event;

import com.devlab.reservationservice.domain.event.ReservationCreated;
import org.springframework.context.ApplicationEvent;

public class ReservationCreatedApplicationEvent extends ApplicationEvent {

    private final ReservationCreated payload;

    public ReservationCreatedApplicationEvent(Object source, ReservationCreated payload) {
        super(source);
        this.payload = payload;
    }

    public ReservationCreated getPayload() {
        return payload;
    }
}
