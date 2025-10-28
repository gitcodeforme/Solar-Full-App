package com.shreesolar.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OrderDTO {
    private Long id;
    private Long customerId;
    private Long productId;
    private Double totalAmount;
    private String paymentStatus;
    private LocalDateTime orderDate;
}

