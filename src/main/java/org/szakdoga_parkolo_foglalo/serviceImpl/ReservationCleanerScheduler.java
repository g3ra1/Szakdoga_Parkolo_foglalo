package org.szakdoga_parkolo_foglalo.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.szakdoga_parkolo_foglalo.entity.Reservation;
import org.szakdoga_parkolo_foglalo.repository.ReservationRepository;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class ReservationCleanerScheduler {

    private final ReservationRepository reservationRepository;
    private final CacheManager cacheManager;

    @Scheduled(cron = "0 */5 * * * *")
    @Transactional
    public void cleanupExpiredReservations() {
        LocalDateTime now = LocalDateTime.now();
        Cache cache = cacheManager.getCache("reservations");

        if (cache != null) {
            for (Reservation r : reservationRepository.findByEndTimeBefore(now)) {
                cache.evict(r.getParkingCode());
            }
        }
        reservationRepository.deleteByEndTimeBefore(now);
    }
}
