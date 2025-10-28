package com.shreesolar.controller;

import com.shreesolar.dto.SolarCalculationDTO;
import com.shreesolar.service.SolarCalculatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/solar")
public class SolarCalculatorController {

    @Autowired
    private SolarCalculatorService service;

    @PostMapping("/calculate")
    public SolarCalculationDTO calculateSolar(@RequestParam String location,
                                              @RequestParam double monthlyBill,
                                              @RequestParam double roofArea,
                                              @RequestParam String propertyType) {
        return service.calculateSolar(location, monthlyBill, roofArea, propertyType);
    }
}

