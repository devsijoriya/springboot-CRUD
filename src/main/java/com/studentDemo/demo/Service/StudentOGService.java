package com.studentDemo.demo.Service;

import java.util.UUID;

import com.studentDemo.demo.DTO.StudentOGRequestDTO;
import com.studentDemo.demo.DTO.StudentOGResponseDTO;

public interface StudentOGService {
    StudentOGResponseDTO createStudentOG(StudentOGRequestDTO studentOGRequestDTO);

    StudentOGResponseDTO getStudentOG(UUID engrollment_no);

    String deleteStudentOG(UUID engrollment_no);

    StudentOGResponseDTO updateStudentOG(UUID engrollment_no, StudentOGRequestDTO studentRequestDTO);
}
