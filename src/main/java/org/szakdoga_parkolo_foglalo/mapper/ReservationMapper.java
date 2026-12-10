package org.szakdoga_parkolo_foglalo.mapper;

import org.szakdoga_parkolo_foglalo.dto.input.ReservationRequest;
import org.szakdoga_parkolo_foglalo.dto.output.ReservationOutputDTO;
import org.szakdoga_parkolo_foglalo.entity.Reservation;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public abstract class ReservationMapper {

    public abstract Reservation toEntity(
            ReservationRequest reservationRequest
    );

    public abstract ReservationOutputDTO toDto(
            Reservation reservation
    );

    @AfterMapping
    protected void setParkingId(
            Reservation reservation,
            @MappingTarget ReservationOutputDTO reservationOutputDTO
    ) {
        if (reservation.getParkingSpot() != null) {
            reservationOutputDTO.setParkingSpotId(
                    reservation.getParkingSpot().getId()
            );
        }
    }
}
