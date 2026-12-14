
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
public class staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String StaffCode;

    @Column(nullable = false)
    private String Name;

    @Column(nullable = false)
    private int Age;

    @Column(nullable = false)
    private String Gender;

    @Column(nullable = false, unique = true)
    private String Email;

    @Column(nullable = false, unique = true)
    private Long PhoneNumber;

    @Column(nullable = false)
    private String Role;

    @Column(nullable = false)
    private double Salary;
}
