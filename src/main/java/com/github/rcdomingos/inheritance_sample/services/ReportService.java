package com.github.rcdomingos.inheritance_sample.services;


import com.github.rcdomingos.inheritance_sample.dtos.GrafanaReportDto;
import com.github.rcdomingos.inheritance_sample.dtos.QuickSightReportDto;
import com.github.rcdomingos.inheritance_sample.dtos.ReportDto;
import com.github.rcdomingos.inheritance_sample.dtos.requests.CreateGrafanaReportRequest;
import com.github.rcdomingos.inheritance_sample.dtos.requests.CreateQuickSightReportRequest;
import com.github.rcdomingos.inheritance_sample.dtos.requests.CreateReportRequest;
import com.github.rcdomingos.inheritance_sample.entities.GrafanaReportEntity;
import com.github.rcdomingos.inheritance_sample.entities.QuickSightReportEntity;
import com.github.rcdomingos.inheritance_sample.entities.ReportEntity;
import com.github.rcdomingos.inheritance_sample.exceptions.ResourceNotFoundException;
import com.github.rcdomingos.inheritance_sample.respositories.ReportRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import static com.github.rcdomingos.inheritance_sample.constants.ReportType.GRAFANA;
import static com.github.rcdomingos.inheritance_sample.constants.ReportType.QUICKSIGHT;


@Slf4j
@Service
@RequiredArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;

    @Transactional
    public ReportDto createReport(CreateReportRequest request) {
        log.info("Request to create a new report of type {}", request.getClass().getSimpleName());
        ReportEntity entity;

        switch (request.getType()) {
            case QUICKSIGHT -> {
                CreateQuickSightReportRequest qsRequest = (CreateQuickSightReportRequest) request;
                QuickSightReportEntity qsEntity = new QuickSightReportEntity();
                qsEntity.setQuickSightDashboardId(qsRequest.getQuickSightDashboardId());
                entity = qsEntity;
            }
            case GRAFANA -> {
                CreateGrafanaReportRequest gfRequest = (CreateGrafanaReportRequest) request;
                GrafanaReportEntity gfEntity = new GrafanaReportEntity();
                gfEntity.setGrafanaDashboardUrl(gfRequest.getGrafanaDashboardUrl());
                gfEntity.setGrafanaDashboardId(gfRequest.getGrafanaDashboardId());
                entity = gfEntity;
            }
            default -> throw new IllegalArgumentException("Unsupported report type: " + request.getType());
        }

        // Seta os campos comuns
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        entity.setUsername("user.test");

        ReportEntity savedEntity = reportRepository.save(entity);
        log.info("Report created successfully with ID: {}", savedEntity.getId());
        return mapEntityToDto(savedEntity);
    }

    public Page<ReportDto> findAllReports(Pageable pageable) {
        log.info("Fetching all reports paged");
        Page<ReportEntity> entityPage = reportRepository.findAll(pageable);
        return entityPage.map(this::mapEntityToDto);
    }

    public ReportDto findReportById(Long id) {
        log.info("Fetching report with ID: {}", id);
        ReportEntity entity = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with ID: " + id));
        return mapEntityToDto(entity);
    }

    @Transactional
    public ReportDto updateReport(Long id, CreateReportRequest request) {
        log.info("Request to update report with ID: {}", id);
        ReportEntity entity = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with ID: " + id));


        // Atualiza campos comuns
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());

        switch (request.getType()) {
            case QUICKSIGHT -> {
                // Check if the request type matches the entity type before casting
                if (entity instanceof QuickSightReportEntity qsEntity) {
                    CreateQuickSightReportRequest qsRequest = (CreateQuickSightReportRequest) request;
                    qsEntity.setQuickSightDashboardId(qsRequest.getQuickSightDashboardId());
                } else {
                    throw new IllegalArgumentException("Type mismatch: Cannot update a non-QuickSight report with QuickSight data.");
                }
            }
            case GRAFANA -> {
                // Check if the request type matches the entity type before casting
                if (entity instanceof GrafanaReportEntity gfEntity) {
                    CreateGrafanaReportRequest gfRequest = (CreateGrafanaReportRequest) request;
                    gfEntity.setGrafanaDashboardUrl(gfRequest.getGrafanaDashboardUrl());
                    gfEntity.setGrafanaDashboardId(gfRequest.getGrafanaDashboardId());
                } else {
                    throw new IllegalArgumentException("Type mismatch: Cannot update a non-Grafana report with Grafana data.");
                }
            }
            default -> throw new IllegalArgumentException("Unsupported report type for update: " + request.getType());
        }

        ReportEntity updatedEntity = reportRepository.save(entity);
        return mapEntityToDto(updatedEntity);
    }

    @Transactional
    public void deleteReport(Long id) {
        log.info("Request to delete report with ID: {}", id);
        ReportEntity entity = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report not found with ID: " + id));


        reportRepository.delete(entity);
        log.info("Report with ID {} deleted successfully", id);
    }


    /**
     * Helper method to map an entity to its corresponding DTO based on its actual type.
     */
    private ReportDto mapEntityToDto(ReportEntity entity) {
        if (entity instanceof QuickSightReportEntity qsEntity) {
            QuickSightReportDto dto = new QuickSightReportDto();
            dto.setQuickSightDashboardId(qsEntity.getQuickSightDashboardId());
            // Copia campos comuns
            copyCommonFieldsToDto(entity, dto);
            dto.setType(QUICKSIGHT);
            return dto;
        }
        if (entity instanceof GrafanaReportEntity gfEntity) {
            GrafanaReportDto dto = new GrafanaReportDto();
            dto.setGrafanaDashboardUrl(gfEntity.getGrafanaDashboardUrl());
            dto.setGrafanaDashboardId(gfEntity.getGrafanaDashboardId());
            // Copia campos comuns
            copyCommonFieldsToDto(entity, dto);
            dto.setType(GRAFANA);
            return dto;
        }
        throw new IllegalStateException("Unknown report entity type: " + entity.getClass().getName());
    }

    private void copyCommonFieldsToDto(ReportEntity source, ReportDto destination) {
        destination.setId(source.getId());
        destination.setExternalId(source.getExternalId());
        destination.setName(source.getName());
        destination.setDescription(source.getDescription());
        destination.setUsername(source.getUsername());
        destination.setCreatedAt(source.getCreatedAt());
    }
}
