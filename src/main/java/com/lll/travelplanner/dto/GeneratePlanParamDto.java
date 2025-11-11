package com.lll.travelplanner.dto;


import lombok.Data;

import java.util.List;

@Data
public class GeneratePlanParamDto {
    private Long userId;
    private String destination;
    private int duration;
    private int budget;
    private int person;
    private List<String> preferences;
    private String departureDate;
}
