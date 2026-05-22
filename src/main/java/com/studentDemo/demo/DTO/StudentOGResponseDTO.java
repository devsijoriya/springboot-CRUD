package com.studentDemo.demo.DTO;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentOGResponseDTO {
    UUID engrollment_no;
    String student_name;
    int age;
    String program_name;
    String address;
}
