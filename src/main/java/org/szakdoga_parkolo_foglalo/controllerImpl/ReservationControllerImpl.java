package org.szakdoga_parkolo_foglalo.controllerImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.szakdoga_parkolo_foglalo.controller.ReservationController;
import org.szakdoga_parkolo_foglalo.dto.input.ReservationRequest;
import org.szakdoga_parkolo_foglalo.dto.output.ReservationOutputDTO;
import org.szakdoga_parkolo_foglalo.service.ReservationService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReservationControllerImpl implements ReservationController {

    private final ReservationService reservationService;

    @Override
    public ResponseEntity<String> autoBook(ReservationRequest request) {
        return ResponseEntity.ok(reservationService.autoBookFirstAvailableSpot(request));
    }

    @Override
    public ResponseEntity<String> parkingCancellation(String code) {
        reservationService.setParkingCancellation(code);
        return ResponseEntity.ok("A foglalás sikeresen meg lett szakítva!");
    }


    @Override
    public ResponseEntity<String> extendReservation(String code, LocalDateTime newEndTime) {
        return ResponseEntity.ok(reservationService.extendReservation(code, newEndTime));
    }


    @Override
    public ResponseEntity<ReservationOutputDTO> getCode(String parkingCode) {
        return ResponseEntity.ok(reservationService.getParking(parkingCode));
    }

    @Override
    public ResponseEntity<List<ReservationOutputDTO>> getAllReservation() {
        return ResponseEntity.ok(reservationService.getAllReservation());
    }
}