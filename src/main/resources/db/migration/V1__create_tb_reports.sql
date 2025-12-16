CREATE TABLE tb_reports (
    id_report BIGINT AUTO_INCREMENT PRIMARY KEY NOT NULL,
    ds_external_id CHAR(36) NOT NULL UNIQUE DEFAULT (UUID()),
    nm_report_type VARCHAR(36) NOT NULL,
    nm_name VARCHAR(255),
    ds_description TEXT,
    ds_username VARCHAR(100) NOT NULL,
    dt_created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    dt_updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);