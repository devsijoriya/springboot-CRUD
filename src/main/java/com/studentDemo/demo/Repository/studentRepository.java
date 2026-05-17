package com.studentDemo.demo.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentDemo.demo.Entity.student;

public interface studentRepository extends JpaRepository<student, UUID> {

}
