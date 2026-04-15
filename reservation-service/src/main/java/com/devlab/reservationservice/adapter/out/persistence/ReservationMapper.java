package com.devlab.reservationservice.adapter.out.persistence;

import com.devlab.reservationservice.domain.model.Reservation;
import org.springframework.stereotype.Component;

@Component
class ReservationMapper {

    ReservationJpaEntity toEntity(Reservation reservation) {
        return new ReservationJpaEntity(
                reservation.getId(),
                reservation.getUserId(),
                reservation.getPropertyId(),
                reservation.getRoomType(),
                reservation.getCheckIn(),
                reservation.getCheckOut(),
                reservation.getGuestCount(),
                reservation.getStatus()
        );
    }

    Reservation toDomain(ReservationJpaEntity entity) {
        return Reservation.reconstitute(
                entity.getId(),
                entity.getUserId(),
                entity.getPropertyId(),
                entity.getRoomType(),
                entity.getCheckIn(),
                entity.getCheckOut(),
                entity.getGuestCount(),
                entity.getStatus()
        );
    }
}
