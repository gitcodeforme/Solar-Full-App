package com.shreesolar.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class BookingDTO {
    private Long id;
    private Long customerId;
    private LocalDateTime bookingDate;
    private String status; // Confirmed, Pending, Cancelled
}
