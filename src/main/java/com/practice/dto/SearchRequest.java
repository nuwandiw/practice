package com.practice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchRequest {
    private String location;
    private LocalDate startDate;
    private Integer startHour;
    private Integer durationHours;
    private Integer minCapacity;
    private Double minPrice;
    private Double maxPrice;
    private Double minRating;
    private List<String> amenities;
    private String sortBy; // price, rating, capacity
    private String sortOrder; // asc, desc
    private String viewType; // list, grid
}
