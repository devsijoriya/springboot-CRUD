package com.studentDemo.demo.ServiceImpl;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.studentDemo.demo.DTO.EmployeeRequestDTO;
import com.studentDemo.demo.DTO.EmployeeResponseDTO;
import com.studentDemo.demo.Entity.Employee;
import com.studentDemo.demo.Repository.EmployeeRepository;
import com.studentDemo.demo.Service.EmployeeService;

@Service

public class EmployeeServiceImpl implements EmployeeService {
    public EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO) {
        Employee employee = new Employee();
        employee.setEmpName(employeeRequestDTO.getEmpName());
        employee.setAge(employeeRequestDTO.getAge());
        employee.setPosition_name(employeeRequestDTO.getPosition_name());
        employee.setAddress(employeeRequestDTO.getAddress());

        Employee newEmployee = employeeRepository.save(employee);

        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();
        employeeResponseDTO.setEmp_id(newEmployee.getEmp_id());
        employeeResponseDTO.setEmpName(newEmployee.getEmpName());
        employeeResponseDTO.setAge(newEmployee.getAge());
        employeeResponseDTO.setPosition_name(newEmployee.getPosition_name());
        employeeResponseDTO.setAddress(newEmployee.getAddress());

        return employeeResponseDTO;
    }

    @Override
    public EmployeeResponseDTO getEmployee(UUID emp_id) {
        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();
        Employee employee = employeeRepository.getReferenceById(emp_id);

        employeeResponseDTO.setEmp_id(employee.getEmp_id());
        employeeResponseDTO.setEmpName(employee.getEmpName());
        employeeResponseDTO.setAge(employee.getAge());
        employeeResponseDTO.setPosition_name(employee.getPosition_name());
        employeeResponseDTO.setAddress(employee.getAddress());

        return employeeResponseDTO;
    }

    @Override
    public String deleteEmployee(UUID emp_id) {
        employeeRepository.deleteById(emp_id);
        return "Employee Deleted";
    }

    @Override
    public EmployeeResponseDTO updateEmployee(UUID emp_id, EmployeeRequestDTO employeeRequestDTO) {

        Employee employee = employeeRepository.getReferenceById(emp_id);
        employee.setEmpName(employeeRequestDTO.getEmpName());
        employee.setAge(employeeRequestDTO.getAge());
        employee.setPosition_name(employeeRequestDTO.getPosition_name());
        employee.setAddress(employeeRequestDTO.getAddress());

        Employee newEmployee = employeeRepository.save(employee);

        EmployeeResponseDTO employeeResponseDTO = new EmployeeResponseDTO();
        employeeResponseDTO.setEmp_id(newEmployee.getEmp_id());
        employeeResponseDTO.setEmpName(newEmployee.getEmpName());
        employeeResponseDTO.setAge(newEmployee.getAge());
        employeeResponseDTO.setPosition_name(newEmployee.getPosition_name());
        employeeResponseDTO.setAddress(newEmployee.getAddress());

        return employeeResponseDTO;
    }
}
