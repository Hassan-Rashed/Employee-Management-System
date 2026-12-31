package com.example.EmployeeMangementSystem.repository;

import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface LeaveRequestRepo extends JpaRepository<LeaveRequest, UUID> {
         @Query("SELECT l FROM LeaveRequest l WHERE l.employee.id = :employeeId")
        List<LeaveRequest> findAllByEmployeeId(@Param("employeeId") UUID employeeId);
}
