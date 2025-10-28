package com.shreesolar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SolarCalculation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
