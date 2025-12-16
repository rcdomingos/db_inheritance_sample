package com.github.rcdomingos.inheritance_sample.respositories;


import com.github.rcdomingos.inheritance_sample.entities.ReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<ReportEntity, Long> {
}
