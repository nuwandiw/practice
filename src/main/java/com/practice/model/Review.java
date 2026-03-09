package com.practice.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Review {
    private Long id;
    private Long roomId;
    private String userName;
    private Integer rating;
    private String comment;
}
