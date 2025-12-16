CREATE TABLE tb_quicksight_reports (
    id_report BIGINT PRIMARY KEY NOT NULL,
    ds_quicksight_dashboard_id VARCHAR(255) NOT NULL,

    CONSTRAINT fk_quicksight_report_id FOREIGN KEY (id_report) REFERENCES tb_reports(id_report) ON DELETE CASCADE
);