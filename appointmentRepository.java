
package com.healthcare.hospitalmanagement.repository;

import com.healthcare.hospitalmanagement.entity.appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface appointmentRepository extends JpaRepository<appointment, Long> {
}

