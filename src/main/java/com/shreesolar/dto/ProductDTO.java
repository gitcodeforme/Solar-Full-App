package com.shreesolar.dto;

import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String type;
    private Double price;
    private String description;
    private Boolean active;
}
