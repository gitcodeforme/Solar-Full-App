package com.shreesolar.dto;

import lombok.Data;

@Data
public class ReportDTO {
    private String reportType; // Daily, Weekly, Monthly
    private String generatedBy;
    private String fileUrl;
}
