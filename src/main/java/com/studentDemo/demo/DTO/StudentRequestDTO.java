package com.studentDemo.demo.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentRequestDTO {
    String cusName;
    int contact;
    String membership_type;
    String address;
}
