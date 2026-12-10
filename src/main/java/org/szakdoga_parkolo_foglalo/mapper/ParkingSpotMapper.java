package org.szakdoga_parkolo_foglalo.mapper;

import org.szakdoga_parkolo_foglalo.dto.output.ParkingSpotOutputDTO;
import org.szakdoga_parkolo_foglalo.entity.ParkingSpot;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParkingSpotMapper {
    ParkingSpotOutputDTO toDto(ParkingSpot entity);
}
