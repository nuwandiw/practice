package com.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private Long roomId;
    private String bookerName;
    private String bookerEmail;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
