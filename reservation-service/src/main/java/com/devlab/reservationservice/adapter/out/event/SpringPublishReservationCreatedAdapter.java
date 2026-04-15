package com.devlab.reservationservice.adapter.out.event;

import com.devlab.reservationservice.application.port.out.PublishReservationCreatedPort;
import com.devlab.reservationservice.domain.event.ReservationCreated;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SpringPublishReservationCreatedAdapter implements PublishReservationCreatedPort {

    private final ApplicationEventPublisher applicationEventPublisher;

    public SpringPublishReservationCreatedAdapter(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void publish(ReservationCreated event) {
        applicationEventPublisher.publishEvent(new ReservationCreatedApplicationEvent(this, event));
    }
}
