package com.studentDemo.demo.Service;

import java.util.UUID;

import com.studentDemo.demo.DTO.StudentRequestDTO;
import com.studentDemo.demo.DTO.StudentResponseDTO;

public interface studentService {
    StudentResponseDTO createstudent(StudentRequestDTO studentReqquestDTO);

    StudentResponseDTO getstudent(UUID ctm_ID);

    String deleteStudent(UUID ctm_ID);

    StudentResponseDTO updateStudent(UUID ctm_ID, StudentRequestDTO studentRequestDTO);
}
