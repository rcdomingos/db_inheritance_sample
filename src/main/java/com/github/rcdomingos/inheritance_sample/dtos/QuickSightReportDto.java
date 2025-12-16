package com.github.rcdomingos.inheritance_sample.dtos;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@JsonTypeName("QUICKSIGHT")
public class QuickSightReportDto extends ReportDto {
    private String quickSightDashboardId;
}
