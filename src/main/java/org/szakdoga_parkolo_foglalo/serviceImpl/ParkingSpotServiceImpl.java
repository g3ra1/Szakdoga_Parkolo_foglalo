package org.szakdoga_parkolo_foglalo.serviceImpl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.szakdoga_parkolo_foglalo.dto.output.ParkingSpotOutputDTO;
import org.szakdoga_parkolo_foglalo.entity.ParkingSpot;
import org.szakdoga_parkolo_foglalo.mapper.ParkingSpotMapper;
import org.szakdoga_parkolo_foglalo.repository.ParkingSpotRepository;
import org.szakdoga_parkolo_foglalo.service.ParkingSpotService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingSpotServiceImpl implements ParkingSpotService {

    private final ParkingSpotRepository parkingSpotRepository;
    private final ParkingSpotMapper parkingSpotMapper;

    @Override
    public List<ParkingSpotOutputDTO> getAllSpots() {
        return parkingSpotRepository.findAll().stream()
                .map(parkingSpotMapper::toDto)
                .toList();
    }

    @Override
    public ParkingSpotOutputDTO getSpotById(Long id) {
        ParkingSpot spot = parkingSpotRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Parking spot not found: " + id));
        return parkingSpotMapper.toDto(spot);
    }
}