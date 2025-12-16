package com.github.rcdomingos.inheritance_sample.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "tb_grafana_reports")
@DiscriminatorValue("GRAFANA")
@ToString(callSuper = true)
public class GrafanaReportEntity extends ReportEntity {

    @Column(name = "ds_grafana_dashboard_url", nullable = false)
    private String grafanaDashboardUrl;

    @Column(name = "ds_grafana_dashboard_id")
    private String grafanaDashboardId;
}