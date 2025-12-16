package com.github.rcdomingos.inheritance_sample.dtos;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@JsonTypeName("GRAFANA")
public class GrafanaReportDto extends ReportDto {
    private String grafanaDashboardUrl;
    private String grafanaDashboardId;
}