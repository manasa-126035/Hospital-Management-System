
package com.healthcare.hospitalmanagement.repository;

import com.healthcare.hospitalmanagement.entity.billing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface billingRepository extends JpaRepository<billing, Long> {
}
