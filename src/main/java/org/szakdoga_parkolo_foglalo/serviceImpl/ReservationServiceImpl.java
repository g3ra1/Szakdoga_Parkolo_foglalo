package org.szakdoga_parkolo_foglalo.serviceImpl;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.szakdoga_parkolo_foglalo.dto.output.ReservationOutputDTO;
import org.szakdoga_parkolo_foglalo.mapper.ReservationMapper;
import lombok.RequiredArgsConstructor;
import org.szakdoga_parkolo_foglalo.dto.input.ReservationRequest;
import org.szakdoga_parkolo_foglalo.entity.ParkingSpot;
import org.szakdoga_parkolo_foglalo.entity.Reservation;
import org.szakdoga_parkolo_foglalo.repository.ParkingSpotRepository;
import org.szakdoga_parkolo_foglalo.repository.ReservationRepository;
import org.szakdoga_parkolo_foglalo.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ParkingSpotRepository parkingSpotRepository;
    private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;


    @Override
    @Transactional
    public String autoBookFirstAvailableSpot(ReservationRequest request) {

        LocalDateTime startTime = (request.getStartTime() != null) ? request.getStartTime() : LocalDateTime.now();
        LocalDateTime endTime = request.getEndTime();

        ParkingSpot freeSpot = parkingSpotRepository.findFirstByOccupiedFalseOrderByIdAsc()
                .orElseThrow(() -> new IllegalStateException("Sajnos jelenleg egyetlen parkolóhely sem szabad!"));
        freeSpot.setOccupied(true);

        Reservation currentParking = new Reservation();
        currentParking.setNumberPlate(request.getNumberPlate());
        currentParking.setStartTime(startTime);
        currentParking.setEndTime(endTime);
        currentParking.setParkingSpot(freeSpot);
        String parkingCode = parkingCodeGenerator();
        currentParking.setParkingCode(parkingCode);

        parkingSpotRepository.save(freeSpot);
        reservationRepository.save(currentParking);

        return "Sikeres foglalás, a parkolókódja: " + parkingCode;
    }



    @Override
    @Transactional
    @CacheEvict(value = "reservations", key = "#parkingCode")
    public void setParkingCancellation(String parkingCode) {
        Reservation reservation = reservationRepository.findByParkingCode(parkingCode)
                .orElseThrow(() -> new IllegalArgumentException("Nem található parkolás ezzel a kóddal: " + parkingCode));

        ParkingSpot spot = reservation.getParkingSpot();
        if (spot != null) {
            spot.setOccupied(false);
            parkingSpotRepository.save(spot);
        }

        reservationRepository.delete(reservation);
    }

    @Override
    @Transactional
    @CacheEvict(value = "reservations", key = "#parkingCode")
    public String extendReservation(String parkingCode, LocalDateTime newEndTime) {

        if (newEndTime == null) {
            throw new IllegalArgumentException("Az új befejező időpont nem lehet null!");
        }

        Reservation reservation = reservationRepository.findByParkingCode(parkingCode)
                .orElseThrow(() -> new IllegalArgumentException("Érvénytelen lemondási kód: " + parkingCode));

        if (reservation.getEndTime() == null) {
            throw new IllegalArgumentException("A foglalásnak nincs befejező időpontja!");
        }

        if (reservation.getEndTime().isBefore(LocalDateTime.now())) {
            throw new IllegalStateException("Ez a foglalás már lejárt, nem hosszabbítható meg!");
        }

        if (!newEndTime.isAfter(reservation.getEndTime())) {
            throw new IllegalArgumentException("Az új befejező időpontnak későbbre kell esnie, mint a jelenlegi: " + reservation.getEndTime());
        }

        reservation.setEndTime(newEndTime);
        reservationRepository.save(reservation);

        return "Sikeres meghosszabbítás, a parkolókódja és új ideje: " + parkingCode + " " + newEndTime;
    }

    @Override
    @Cacheable(value = "reservations", key = "#parkingCode")
    public ReservationOutputDTO getParking(String parkingCode) {
        Reservation reservation = reservationRepository.findByParkingCode(parkingCode)
                .orElseThrow(() -> new IllegalArgumentException("Nem található parkolás ezzel a kóddal: " + parkingCode));
        return reservationMapper.toDto(reservation);
    }


    @Override
    public List<ReservationOutputDTO> getAllReservation(){
        return  reservationRepository.findAll().stream()
                .map(reservationMapper::toDto)
                .toList();
    }
    public String parkingCodeGenerator() {
        String CHARACTER_STOCK = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        SecureRandom random = new SecureRandom();
        String parkingCode;

        do {
            StringBuilder sb = new StringBuilder(6);
            for (int i = 0; i < 6; i++) {
                sb.append(CHARACTER_STOCK.charAt(random.nextInt(CHARACTER_STOCK.length())));
            }
            parkingCode = sb.toString();
        } while (reservationRepository.existsByParkingCode(parkingCode));

        return parkingCode;
    }
}
