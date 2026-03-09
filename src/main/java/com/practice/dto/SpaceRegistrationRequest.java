package com.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpaceRegistrationRequest {
    private String ownerName;
    private String ownerEmail;
    private String ownerPhone;
    private String spaceName;
    private String description;
    private String location;
    private Integer capacity;
    private Double pricePerHour;
    private List<String> amenities;
    private String imageUrl;
}
