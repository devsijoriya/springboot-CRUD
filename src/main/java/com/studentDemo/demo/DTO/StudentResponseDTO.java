package com.studentDemo.demo.DTO;

import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {
    UUID ctm_ID;
    String cusName;
    int contact;
    String membership_type;
    String address;
}
