package com.healthcare.hospitalmanagement.repository;


import com.healthcare.hospitalmanagement.entity.patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface patientRepository extends JpaRepository<patient,Long> {
}
