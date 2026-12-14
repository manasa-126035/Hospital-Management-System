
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
public class medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String MedicineCode;

    @Column(nullable = false)
    private String MedicineName;

    @Column(nullable = false)
    private String Category;

    @Column(nullable = false)
    private String Manufacturer;

    @Column(nullable = false)
    private double Price;

    @Column(nullable = false)
    private int Quantity;

    @Column(nullable = false)
    private LocalDate ExpiryDate;

    @Column(nullable = false)
    private String Description;
}

