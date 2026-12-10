package org.szakdoga_parkolo_foglalo.serviceImpl;

import lombok.RequiredArgsConstructor;
import org.szakdoga_parkolo_foglalo.repository.ReservationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ReservationCleanerScheduler {

    private final ReservationRepository reservationRepository;

    @Scheduled(cron = "0 * * * * *")
    public void cleanupExpiredReservations() {
        reservationRepository.deleteByEndTimeBefore(LocalDateTime.now());
    }
}
