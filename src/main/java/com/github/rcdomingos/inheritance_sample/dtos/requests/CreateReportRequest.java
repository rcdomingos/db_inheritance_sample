package com.github.rcdomingos.inheritance_sample.dtos.requests;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.github.rcdomingos.inheritance_sample.constants.ReportType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        property = "type",
        visible = true
)

@JsonSubTypes({
        @JsonSubTypes.Type(value = CreateQuickSightReportRequest.class, name = "QUICKSIGHT"),
        @JsonSubTypes.Type(value = CreateGrafanaReportRequest.class, name = "GRAFANA")
})
public abstract class CreateReportRequest {
    @NotBlank
    private String name;
    private String description;
    @NotNull(message = "Report type cannot be null")
    private ReportType type;
}