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
@Table(name = "employee")

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID emp_id;

    @Column(name = "employee_name", nullable = true)
    String empName;

    @Column(nullable = true)
    int age;

    @Column(nullable = true)
    String position_name;

    @Column(nullable = true)
    String address;
}
