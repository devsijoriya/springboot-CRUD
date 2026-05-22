package com.studentDemo.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentOGRequestDTO {
    String student_name;
    int age;
    String program_name;
    String address;

}
