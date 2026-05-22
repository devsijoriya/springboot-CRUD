package com.studentDemo.demo.Service;

import java.util.UUID;

import com.studentDemo.demo.DTO.EmployeeRequestDTO;
import com.studentDemo.demo.DTO.EmployeeResponseDTO;
import com.studentDemo.demo.Entity.Employee;

public interface EmployeeService {
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);

    EmployeeResponseDTO getEmployee(UUID emp_id);

    String deleteEmployee(UUID emp_id);

    EmployeeResponseDTO updateEmployee(UUID emp_id, EmployeeRequestDTO employeeRequestDTO);
}
