package com.studentDemo.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EmployeeRequestDTO {
    String empName;
    int age;
    String position_name;
    String address;

}
