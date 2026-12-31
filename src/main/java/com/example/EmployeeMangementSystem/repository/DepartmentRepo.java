package com.example.EmployeeMangementSystem.repository;

import com.example.EmployeeMangementSystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DepartmentRepo extends JpaRepository<Department, UUID> {
}
