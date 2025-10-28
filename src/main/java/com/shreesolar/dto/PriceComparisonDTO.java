package com.shreesolar.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PriceComparisonDTO {

    private double systemKW;
    private double ourPrice;
    private double marketPrice;
    private double savings;
}
