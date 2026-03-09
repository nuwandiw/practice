package com.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpaceRegistrationResponse {
    private boolean success;
    private String message;
    private Long spaceId;
}
