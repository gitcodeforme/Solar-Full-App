package com.shreesolar.controller;

import com.shreesolar.dto.PriceComparisonDTO;
import com.shreesolar.service.PriceComparisonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/price")
public class PriceComparisonController {

    @Autowired
    private PriceComparisonService service;

    @GetMapping("/compare")
    public PriceComparisonDTO compare(@RequestParam double systemKW) {
        return service.comparePrice(systemKW);
    }
}
