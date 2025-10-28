package com.shreesolar.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TicketDTO {
    private Long id;
    private Long customerId;
    private String issue;
    private String priority; // Low, Medium, High
    private String status;   // Open, In Progress, Closed
    private LocalDateTime createdAt;
}
