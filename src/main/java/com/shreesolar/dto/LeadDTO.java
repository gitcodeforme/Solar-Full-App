package com.shreesolar.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class LeadDTO {
    private Long id;
    private String name;
    private String contactNo;
    private String email;
    private String address;
    private String status; // New, Follow-Up, Converted
    private LocalDateTime createdAt;
}
