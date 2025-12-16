package com.github.rcdomingos.inheritance_sample.controllers;

import com.github.rcdomingos.inheritance_sample.dtos.ReportDto;
import com.github.rcdomingos.inheritance_sample.dtos.requests.CreateReportRequest;
import com.github.rcdomingos.inheritance_sample.services.ReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/reports")
public class ReportController {
    private final ReportService reportService;

    /**
     * POST /api/v1/reports
     * Creates a new report. The request body's "type" property will determine
     * which kind of report is created (e.g., QUICKSIGHT, GRAFANA).
     */
    @PostMapping
    public ResponseEntity<ReportDto> createReport(@Valid @RequestBody CreateReportRequest request) {
        log.info("Request to create a new report of type {}", request.getClass().getSimpleName());
        ReportDto createdReport = reportService.createReport(request);
        return new ResponseEntity<>(createdReport, HttpStatus.CREATED);
    }

    /**
     * GET /api/v1/reports
     * Fetches a paginated list of all report types.
     * Supports pagination and sorting via URL parameters (e.g., ?page=0&size=10&sort=name,asc)
     */
    @GetMapping
    public ResponseEntity<Page<ReportDto>> getAllReports(Pageable pageable) {
        log.info("Request to fetch all reports, page: {}, size: {}", pageable.getPageNumber(), pageable.getPageSize());
        Page<ReportDto> reports = reportService.findAllReports(pageable);
        return ResponseEntity.ok(reports);
    }

    /**
     * GET /api/v1/reports/{id}
     * Fetches a single report by its ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ReportDto> getReportById(@PathVariable Long id) {
        log.info("Request to fetch report with ID: {}", id);
        ReportDto report = reportService.findReportById(id);
        return ResponseEntity.ok(report);
    }

    /**
     * PUT /api/v1/reports/{id}
     * Updates an existing report. The request body's "type" must match the existing report's type.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ReportDto> updateReport(@PathVariable Long id,
                                                  @Valid @RequestBody CreateReportRequest request) {
        log.info("Request to update report with ID: {}", id);
        ReportDto updatedReport = reportService.updateReport(id, request);
        return ResponseEntity.ok(updatedReport);
    }

    /**
     * DELETE /api/v1/reports/{id}
     * Deletes a report by its ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        log.info("Request to delete report with ID: {}", id);
        reportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }
}
