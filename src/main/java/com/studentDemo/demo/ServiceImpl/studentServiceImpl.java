package com.studentDemo.demo.ServiceImpl;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentDemo.demo.DTO.StudentRequestDTO;
import com.studentDemo.demo.DTO.StudentResponseDTO;
import com.studentDemo.demo.Entity.student;
import com.studentDemo.demo.Repository.studentRepository;
import com.studentDemo.demo.Service.studentService;

@Service
public class studentServiceImpl implements studentService {
    public studentRepository studentrepository;

    @Autowired
    public studentServiceImpl(studentRepository studentrepository) {
        this.studentrepository = studentrepository;
    }

    @Override
    public StudentResponseDTO createstudent(StudentRequestDTO studentRequestDTO) {
        student student1 = new student();
        student1.setCusName(studentRequestDTO.getCusName());
        student1.setContact(studentRequestDTO.getContact());
        student1.setMembership_type(studentRequestDTO.getMembership_type());
        student1.setAddress(studentRequestDTO.getAddress());

        student newStudent = studentrepository.save(student1);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        studentResponseDTO.setCtm_ID(newStudent.getCtm_ID());
        studentResponseDTO.setCusName(newStudent.getCusName());
        studentResponseDTO.setContact(newStudent.getContact());
        studentResponseDTO.setMembership_type(newStudent.getMembership_type());
        studentResponseDTO.setAddress(newStudent.getAddress());

        return studentResponseDTO;
    }

    @Override
    public StudentResponseDTO getstudent(UUID ctm_ID) {
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();
        student student1 = studentrepository.getReferenceById(ctm_ID);

        studentResponseDTO.setCtm_ID(student1.getCtm_ID());
        studentResponseDTO.setCusName(student1.getCusName());
        studentResponseDTO.setContact(student1.getContact());
        studentResponseDTO.setMembership_type(student1.getMembership_type());
        studentResponseDTO.setAddress(student1.getAddress());

        return studentResponseDTO;
    }

    @Override
    public String deleteStudent(UUID ctm_ID) {
        studentrepository.deleteById(ctm_ID);
        return "Student Deleted";
    }

    @Override
    public StudentResponseDTO updateStudent(UUID ctm_ID, StudentRequestDTO studentRequestDTO) {
        student student1 = studentrepository.getReferenceById(ctm_ID);

        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        student1.setAddress(studentRequestDTO.getAddress());
        student1.setContact(studentRequestDTO.getContact());
        student1.setCusName(studentRequestDTO.getCusName());
        student1.setMembership_type(studentRequestDTO.getMembership_type());

        student newstudent = studentrepository.save(student1);
        studentResponseDTO.setCtm_ID(newstudent.getCtm_ID());
        studentResponseDTO.setCusName(newstudent.getCusName());
        studentResponseDTO.setContact(newstudent.getContact());
        studentResponseDTO.setMembership_type(newstudent.getMembership_type());
        studentResponseDTO.setAddress(newstudent.getAddress());

        return studentResponseDTO;
    }
}
