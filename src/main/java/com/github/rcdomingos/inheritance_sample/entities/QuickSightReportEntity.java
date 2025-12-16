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
@Table(name = "tb_quicksight_reports")
@DiscriminatorValue("QUICKSIGHT")
@ToString(callSuper = true)
public class QuickSightReportEntity extends ReportEntity {

    @Column(name = "ds_quicksight_dashboard_id", nullable = false)
    private String quickSightDashboardId;
}