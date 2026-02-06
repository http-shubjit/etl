package com.example.etl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.etl.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
