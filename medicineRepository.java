
package com.healthcare.hospitalmanagement.repository;

import com.healthcare.hospitalmanagement.entity.medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface medicineRepository extends JpaRepository<medicine, Long> {
}

