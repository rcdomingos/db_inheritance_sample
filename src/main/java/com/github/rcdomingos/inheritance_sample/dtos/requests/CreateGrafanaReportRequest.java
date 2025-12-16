package com.github.rcdomingos.inheritance_sample.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreateGrafanaReportRequest extends CreateReportRequest {
    @NotBlank
    private String grafanaDashboardUrl;

    @NotBlank
    private String grafanaDashboardId;
}