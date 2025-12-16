package com.github.rcdomingos.inheritance_sample.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreateQuickSightReportRequest extends CreateReportRequest {
    @NotBlank
    private String quickSightDashboardId;
}