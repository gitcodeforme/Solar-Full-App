package com.shreesolar.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class InstallationDTO {
    private Long id;
    private Long orderId;
    private LocalDateTime installationDate;
    private String installerName;
    private String status; // Scheduled, Completed, Delayed
}
