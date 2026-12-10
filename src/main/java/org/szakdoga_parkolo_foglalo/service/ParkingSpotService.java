package org.szakdoga_parkolo_foglalo.service;

import org.szakdoga_parkolo_foglalo.dto.output.ParkingSpotOutputDTO;

import java.util.List;

public interface ParkingSpotService {
    List<ParkingSpotOutputDTO> getAllSpots();
    ParkingSpotOutputDTO getSpotById(Long id);
}
