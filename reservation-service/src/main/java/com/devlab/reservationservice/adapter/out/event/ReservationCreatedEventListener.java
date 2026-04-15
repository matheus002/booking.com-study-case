package com.devlab.reservationservice.adapter.out.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class ReservationCreatedEventListener {

    private static final Logger log = LoggerFactory.getLogger(ReservationCreatedEventListener.class);

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onReservationCreated(ReservationCreatedApplicationEvent event) {
        var payload = event.getPayload();
        log.info(
                "reservationCreated: reservationId={}, userId={}, propertyId={}, roomType={}, occurredAt={}",
                payload.reservationId(),
                payload.userId(),
                payload.propertyId(),
                payload.roomType(),
                payload.occurredAt()
        );
    }
}
