package com.shreesolar.service;

import com.shreesolar.dto.PriceComparisonDTO;
import com.shreesolar.entity.Lead;
import com.shreesolar.entity.Lead.LeadSource;
import com.shreesolar.entity.PriceComparison;
import com.shreesolar.repository.LeadRepository;
import com.shreesolar.repository.PriceComparisonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PriceComparisonService {

    @Autowired
    private PriceComparisonRepository priceRepo;

    @Autowired
    private LeadRepository leadRepository;

    public PriceComparisonDTO comparePrice(double systemKW) {
        double ourPrice = systemKW * 50000;
        double marketPrice = systemKW * 65000;
        double savings = marketPrice - ourPrice;

        PriceComparison pc = PriceComparison.builder()
                .systemKW(systemKW)
                .ourPrice(ourPrice)
                .marketPrice(marketPrice)
                .savings(savings)
                .build();
        priceRepo.save(pc);

        Lead lead = Lead.builder()
                .name("Anonymous")
                .phone("")
                .email("")
                .source(LeadSource.PRICE_COMPARISON)
                .build();
        leadRepository.save(lead);

        return PriceComparisonDTO.builder()
                .systemKW(systemKW)
                .ourPrice(ourPrice)
                .marketPrice(marketPrice)
                .savings(savings)
                .build();
    }
}
