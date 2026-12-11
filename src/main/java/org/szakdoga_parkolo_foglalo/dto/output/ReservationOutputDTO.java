package org.szakdoga_parkolo_foglalo.dto.output;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationOutputDTO {
    private Long parkingSpotId;
    private String parkingCode;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String numberPlate;
}
