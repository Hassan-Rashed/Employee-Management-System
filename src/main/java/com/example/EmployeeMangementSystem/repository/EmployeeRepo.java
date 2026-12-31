package com.example.EmployeeMangementSystem.repository;

import com.example.EmployeeMangementSystem.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EmployeeRepo extends JpaRepository<Employee, UUID> {

}
