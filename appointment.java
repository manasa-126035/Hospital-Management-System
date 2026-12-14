
package com.healthcare.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String AppointmentCode;

    @Column(nullable = false)
    private Long PatientId;

    @Column(nullable = false)
    private Long DoctorId;

    @Column(nullable = false)
    private LocalDate AppointmentDate;

    @Column(nullable = false)
    private LocalTime AppointmentTime;

    @Column(nullable = false)
    private String Status;

    @Column(nullable = false)
    private String Description;
}

