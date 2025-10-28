package com.shreesolar.controller;

import com.shreesolar.entity.Report;
import com.shreesolar.service.ReportService;
// import com.shreesolar.util.ApiEndpoints;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @PostMapping("/create") // ApiEndpoints.CREATE_REPORT
    public ResponseEntity<Report> createReport(@RequestBody Report report) {
        return ResponseEntity.ok(reportService.createReport(report));
    }

    @GetMapping("/list") // ApiEndpoints.LIST_REPORTS
    public ResponseEntity<List<Report>> getAllReports() {
        return ResponseEntity.ok(reportService.getAllReports());
    }

    @GetMapping("/{id}") // ApiEndpoints.REPORT_BY_ID
    public ResponseEntity<Report> getReportById(@PathVariable Long id) {
        return ResponseEntity.of(reportService.getReportById(id));
    }
}
