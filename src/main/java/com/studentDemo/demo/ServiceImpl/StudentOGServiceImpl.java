package com.studentDemo.demo.ServiceImpl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.studentDemo.demo.DTO.StudentOGRequestDTO;
import com.studentDemo.demo.DTO.StudentOGResponseDTO;
import com.studentDemo.demo.Entity.StudentOG;
import com.studentDemo.demo.Repository.StudentOGRepository;
import com.studentDemo.demo.Service.StudentOGService;

@Service
public class StudentOGServiceImpl implements StudentOGService {
    public StudentOGRepository studentOGRepository;

    public StudentOGServiceImpl(StudentOGRepository studentOGRepository) {
        this.studentOGRepository = studentOGRepository;
    }

    @Override
    public StudentOGResponseDTO createStudentOG(StudentOGRequestDTO studentOGRequestDTO) {
        StudentOG studentOG = new StudentOG();
        studentOG.setStudent_name(studentOGRequestDTO.getStudent_name());
        studentOG.setAge(studentOGRequestDTO.getAge());
        studentOG.setProgram_name(studentOGRequestDTO.getProgram_name());
        studentOG.setAddress(studentOGRequestDTO.getAddress());

        StudentOG newStudentOG = studentOGRepository.save(studentOG);
        StudentOGResponseDTO studentOGResponseDTO = new StudentOGResponseDTO();
        studentOGResponseDTO.setEngrollment_no(newStudentOG.getEngrollment_no());
        studentOGResponseDTO.setStudent_name(newStudentOG.getStudent_name());
        studentOGResponseDTO.setAge(newStudentOG.getAge());
        studentOGResponseDTO.setProgram_name(newStudentOG.getProgram_name());
        studentOGResponseDTO.setAddress(newStudentOG.getAddress());

        return studentOGResponseDTO;
    }

    @Override
    public StudentOGResponseDTO getStudentOG(UUID engrollment_no) {
        StudentOGResponseDTO studentOGResponseDTO = new StudentOGResponseDTO();
        StudentOG studentOG = studentOGRepository.getReferenceById(engrollment_no);

        studentOGResponseDTO.setEngrollment_no(studentOG.getEngrollment_no());
        studentOGResponseDTO.setStudent_name(studentOG.getStudent_name());
        studentOGResponseDTO.setAge(studentOG.getAge());
        studentOGResponseDTO.setProgram_name(studentOG.getProgram_name());
        studentOGResponseDTO.setAddress(studentOG.getAddress());

        return studentOGResponseDTO;
    }

    @Override
    public String deleteStudentOG(UUID engrollment_no) {
        studentOGRepository.deleteById(engrollment_no);
        return "Student Deleted";
    }

    @Override
    public StudentOGResponseDTO updateStudentOG(UUID engrollment_no, StudentOGRequestDTO studentOGRequestDTO) {
        StudentOG studentOG = studentOGRepository.getReferenceById(engrollment_no);
        studentOG.setStudent_name(studentOGRequestDTO.getStudent_name());
        studentOG.setAge(studentOGRequestDTO.getAge());
        studentOG.setProgram_name(studentOGRequestDTO.getProgram_name());
        studentOG.setAddress(studentOGRequestDTO.getAddress());

        StudentOG newStudentOG = studentOGRepository.save(studentOG);

        StudentOGResponseDTO studentOGResponseDTO = new StudentOGResponseDTO();
        studentOGResponseDTO.setEngrollment_no(newStudentOG.getEngrollment_no());
        studentOGResponseDTO.setStudent_name(newStudentOG.getStudent_name());
        studentOGResponseDTO.setAge(newStudentOG.getAge());
        studentOGResponseDTO.setProgram_name(newStudentOG.getProgram_name());
        studentOGResponseDTO.setAddress(newStudentOG.getAddress());

        return studentOGResponseDTO;
    }

}
