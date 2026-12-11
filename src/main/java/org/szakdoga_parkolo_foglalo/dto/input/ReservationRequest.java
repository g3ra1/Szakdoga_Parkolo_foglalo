package org.szakdoga_parkolo_foglalo.dto.input;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReservationRequest {

    @NotEmpty
    private String numberPlate;

    private LocalDateTime startTime;

    @NotNull
    private LocalDateTime endTime;
}