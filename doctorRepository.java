
package com.healthcare.hospitalmanagement.repository;

import com.healthcare.hospitalmanagement.entity.doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface doctorRepository extends JpaRepository<doctor, Long> {
}
