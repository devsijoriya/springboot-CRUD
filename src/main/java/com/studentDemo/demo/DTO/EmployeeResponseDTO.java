package com.studentDemo.demo.DTO;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeResponseDTO {
    UUID emp_id;
    String empName;
    int age;
    String position_name;
    String address;

}
