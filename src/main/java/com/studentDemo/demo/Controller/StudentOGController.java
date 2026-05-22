package com.studentDemo.demo.Controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.studentDemo.demo.DTO.StudentOGRequestDTO;
import com.studentDemo.demo.DTO.StudentOGResponseDTO;
import com.studentDemo.demo.Entity.StudentOG;
import com.studentDemo.demo.Service.StudentOGService;

public class StudentOGController {
    private StudentOGService studentOGService;

    @Autowired
    public StudentOGController(StudentOGService studentOGService) {
        this.studentOGService = studentOGService;
    }

    @PostMapping("/createStudentOG")
    public ResponseEntity<StudentOGResponseDTO> createStudentOG(@RequestBody StudentOGRequestDTO studentOGRequestDTO) {
        return new ResponseEntity<>(studentOGService.createStudentOG(studentOGRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/getStudentOG")
    public ResponseEntity<StudentOGResponseDTO> getStudentOG(@RequestParam UUID engrollment_no) {
        return new ResponseEntity<>(studentOGService.getStudentOG(engrollment_no), HttpStatus.OK);
    }

    @DeleteMapping("/deleteStudentOG")
    public ResponseEntity<String> deleteStudentOG(@RequestParam UUID engrollment_no) {
        return new ResponseEntity<>(studentOGService.deleteStudentOG(engrollment_no), HttpStatus.OK);
    }

    @PutMapping("/updateStudentOG")
    public ResponseEntity<StudentOGResponseDTO> updateStudentOG(@RequestParam UUID engrollment_no,
            @RequestBody StudentOGRequestDTO studentOGRequestDTO) {
        return new ResponseEntity<>(studentOGService.updateStudentOG(engrollment_no, studentOGRequestDTO),
                HttpStatus.OK);
    }

}
