package com.devlab.reservationservice.adapter.out.persistence;

import com.devlab.reservationservice.application.port.out.SaveReservationPort;
import com.devlab.reservationservice.domain.model.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationPersistenceAdapter implements SaveReservationPort {

    private final ReservationJpaRepository jpaRepository;
    private final ReservationMapper mapper;

    public ReservationPersistenceAdapter(ReservationJpaRepository jpaRepository, ReservationMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Reservation save(Reservation reservation) {
        ReservationJpaEntity entity = mapper.toEntity(reservation);
        ReservationJpaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
