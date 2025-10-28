package com.shreesolar.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolarCalculationDTO {

    private String location;
    private double monthlyBill;
    private double roofArea;
    private String propertyType;

    private double recommendedKW;
    private double expectedGeneration;
    private double roi;
    private double monthlySavings;
    private double co2Reduction;
}
