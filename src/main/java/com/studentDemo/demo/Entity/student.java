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
@Table(name = "Customer")

public class student {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID ctm_ID;

    @Column(name = "employee_name", nullable = true)
    String cusName;

    @Column(nullable = true)
    int contact;

    @Column(nullable = true)
    String membership_type;

    @Column(nullable = true)
    String address;
}
