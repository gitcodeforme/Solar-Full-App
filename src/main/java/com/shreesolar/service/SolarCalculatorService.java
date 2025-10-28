package com.shreesolar.service;

import com.shreesolar.dto.SolarCalculationDTO;
import com.shreesolar.entity.Lead;
import com.shreesolar.entity.Lead.LeadSource;
import com.shreesolar.entity.SolarCalculation;
import com.shreesolar.repository.LeadRepository;
import com.shreesolar.repository.SolarCalculationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SolarCalculatorService {

    @Autowired
    private SolarCalculationRepository solarRepo;

    @Autowired
    private LeadRepository leadRepository;

    // Simulated calculation
    public SolarCalculationDTO calculateSolar(String location, double monthlyBill, double roofArea, String propertyType) {

        double recommendedKW = monthlyBill / 7; // simplified formula
        double expectedGeneration = recommendedKW * 4 * 30; // kWh/month
        double roi = recommendedKW * 50000 / (monthlyBill * 12); // simplified ROI
        double monthlySavings = recommendedKW * 7; // simplified
        double co2Reduction = recommendedKW * 0.85; // tons per year

        // Save calculation
        SolarCalculation calc = SolarCalculation.builder()
                .location(location)
                .monthlyBill(monthlyBill)
                .roofArea(roofArea)
                .propertyType(propertyType)
                .recommendedKW(recommendedKW)
                .expectedGeneration(expectedGeneration)
                .roi(roi)
                .monthlySavings(monthlySavings)
                .co2Reduction(co2Reduction)
                .build();
        solarRepo.save(calc);

        // Save lead
        Lead lead = Lead.builder()
                .name("Anonymous")
                .phone("")
                .email("")
                .source(LeadSource.CALCULATOR)
                .build();
        leadRepository.save(lead);

        return SolarCalculationDTO.builder()
                .location(location)
                .monthlyBill(monthlyBill)
                .roofArea(roofArea)
                .propertyType(propertyType)
                .recommendedKW(recommendedKW)
                .expectedGeneration(expectedGeneration)
                .roi(roi)
                .monthlySavings(monthlySavings)
                .co2Reduction(co2Reduction)
                .build();
    }
}
