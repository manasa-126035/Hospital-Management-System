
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
public class billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String BillCode;

    @Column(nullable = false)
    private Long PatientId;

    @Column(nullable = false)
    private Long DoctorId;

    @Column(nullable = false)
    private double ConsultationFee;

    @Column(nullable = false)
    private double MedicineCharges;

    @Column(nullable = false)
    private double TotalAmount;

    @Column(nullable = false)
    private String PaymentMode;

    @Column(nullable = false)
    private String PaymentStatus;

    @Column(nullable = false)
    private LocalDate PaymentDate;
}
