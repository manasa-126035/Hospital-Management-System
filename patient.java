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
public class patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String PatientCode;

    @Column(nullable = false)
    private String Name;

    @Column(nullable = false)
    private int Age;

    @Column(nullable = false)
    private String Gender;

    @Column(nullable = false, unique = true)
    private Long AadharNumber;

    @Column(nullable = false)
    private String BloodGroup;

    @Column(nullable = false, unique = true)
    private String Email;

    @Column(nullable = false, unique = true)
    private Long MobileNumber;
}

