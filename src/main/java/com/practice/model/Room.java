package com.practice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class Room {
    private Long id;
    private String name;
    private String location;
    private String description;
    private Integer capacity;
    private Double pricePerHour;
    private Double rating;
    private Integer reviewCount;
    private List<String> amenities;
    private String imageUrl;
}
