
package com.healthcare.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class medicalReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String ReportCode;

    @Column(nullable = false)
    private Long PatientId;

    @Column(nullable = false)
    private Long DoctorId;

    @Column(nullable = false)
    private String ReportName;

    @Column(nullable = false)
    private String ReportType;

    @Column(nullable = false)
    private LocalDate TestDate;

    @Column(nullable = false)
    private String Result;

    private String Remarks;

    @Column(nullable = false)
    private String ReportStatus;
}
