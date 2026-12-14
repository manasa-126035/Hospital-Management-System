
package com.healthcare.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String DoctorCode;

    @Column(nullable = false)
    private String Name;

    @Column(nullable = false)
    private int Age;

    @Column(nullable = false, unique = true)
    private String Email;

    @Column(nullable = false)
    private String Gender;

    @Column(nullable = false)
    private String Specialization;

    @Column(nullable = false)
    private String Qualification;

    @Column(nullable = false)
    private int Experience;

    @Column(nullable = false)
    private double ConsultationFee;

    @Column(nullable = false, unique = true)
    private Long AadharNo;
}

