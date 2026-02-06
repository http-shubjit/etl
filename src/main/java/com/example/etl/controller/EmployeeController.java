package com.example.etl.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.etl.entity.Employee;
import com.example.etl.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees") 
public class EmployeeController {

    private final EmployeeRepository employeeRepository;
    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping 
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
