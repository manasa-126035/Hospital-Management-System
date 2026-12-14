
package com.healthcare.hospitalmanagement.repository;

import com.healthcare.hospitalmanagement.entity.medicalReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface medicalReportRepository extends JpaRepository<medicalReport, Long> {
}
