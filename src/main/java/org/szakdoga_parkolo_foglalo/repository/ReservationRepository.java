package org.szakdoga_parkolo_foglalo.repository;

import jakarta.transaction.Transactional;
import org.szakdoga_parkolo_foglalo.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    boolean existsByParkingSpotIdAndStartTimeBeforeAndEndTimeAfter(
            Long parkingSpotId,
            LocalDateTime endTime,
            LocalDateTime startTime
    );

    Optional<Reservation> findByParkingCode(String parkingCode);

    boolean existsByParkingCode(String parkingCode);

    void deleteByParkingCode(String parkingCode);

    @Transactional
    void deleteByEndTimeBefore(LocalDateTime now);

    List<Reservation> findByEndTimeBefore(LocalDateTime now);
}
