CREATE TABLE tb_grafana_reports (
    id_report BIGINT PRIMARY KEY NOT NULL,
    ds_grafana_dashboard_url VARCHAR(2048) NOT NULL,
    ds_grafana_dashboard_id VARCHAR(255),

    CONSTRAINT fk_grafana_report_id FOREIGN KEY (id_report) REFERENCES tb_reports(id_report) ON DELETE CASCADE
);