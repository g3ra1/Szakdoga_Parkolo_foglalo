package org.szakdoga_parkolo_foglalo.controllerImpl;

import lombok.RequiredArgsConstructor;
import org.szakdoga_parkolo_foglalo.controller.ParkingSpotController;
import org.szakdoga_parkolo_foglalo.dto.output.ParkingSpotOutputDTO;
import org.szakdoga_parkolo_foglalo.service.ParkingSpotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ParkingSpotControllerImpl implements ParkingSpotController {

    private final ParkingSpotService parkingSpotService;

    public ResponseEntity<List<ParkingSpotOutputDTO>> getAllSpots() {
        return ResponseEntity.ok(parkingSpotService.getAllSpots());
    }

    public ResponseEntity<ParkingSpotOutputDTO> getSpotById(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpotService.getSpotById(id));
    }
}
