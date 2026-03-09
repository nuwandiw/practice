package com.practice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Booking {
    private Long id;
    private Long roomId;
    private String bookerName;
    private String bookerEmail;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double totalPrice;
    private String status; // CONFIRMED, CANCELLED, PENDING
}
