package com.github.rcdomingos.inheritance_sample.dtos;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.github.rcdomingos.inheritance_sample.constants.ReportType;
import lombok.Data;

import java.time.Instant;

@Data
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = QuickSightReportDto.class, name = "QUICKSIGHT"),
        @JsonSubTypes.Type(value = GrafanaReportDto.class, name = "GRAFANA")
})
public abstract class ReportDto {
    private Long id;
    private String externalId;
    private String name;
    private String description;
    private String username;
    private ReportType type;
    private Instant createdAt;
}