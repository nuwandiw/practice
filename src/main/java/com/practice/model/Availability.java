package com.practice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Availability {
    private Long roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private boolean available;
}
