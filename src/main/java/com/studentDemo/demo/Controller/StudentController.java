package com.studentDemo.demo.Controller;

import java.util.UUID;

import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentDemo.demo.DTO.StudentRequestDTO;
import com.studentDemo.demo.DTO.StudentResponseDTO;
import com.studentDemo.demo.Service.studentService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("api/")
public class StudentController {
    private studentService studentservice;

    @Autowired
    public StudentController(studentService studentservice) {
        this.studentservice = studentservice;
    }

    @PostMapping("/createStudent")
    public ResponseEntity<StudentResponseDTO> createstudent(@RequestBody StudentRequestDTO studentRequestDTO) {
        return new ResponseEntity<>(studentservice.createstudent(studentRequestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/getStudent")
    public ResponseEntity<StudentResponseDTO> getstudent(@RequestParam UUID ctm_ID) {
        return new ResponseEntity<>(studentservice.getstudent(ctm_ID), HttpStatus.OK);
    }

    @DeleteMapping("/deleteStudent")
    public ResponseEntity<String> deleteStudent(@RequestParam UUID ctm_ID) {
        return new ResponseEntity<>(studentservice.deleteStudent(ctm_ID), HttpStatus.OK);
    }

    @PutMapping("/updateStudent")
    public ResponseEntity<StudentResponseDTO> updateStudent(@RequestParam UUID ctm_ID,
            @RequestBody StudentRequestDTO studentRequestDTO) {

        return new ResponseEntity<>(studentservice.updateStudent(ctm_ID, studentRequestDTO), HttpStatus.OK);
    }

}
