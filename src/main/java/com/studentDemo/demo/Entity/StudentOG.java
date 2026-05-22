package com.studentDemo.demo.Entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "student")

public class StudentOG {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID engrollment_no;

    @Column(name = "employee_name", nullable = true)
    String student_name;

    @Column(nullable = true)
    int age;

    @Column(nullable = true)
    String program_name;

    @Column(nullable = true)
    String address;
}
