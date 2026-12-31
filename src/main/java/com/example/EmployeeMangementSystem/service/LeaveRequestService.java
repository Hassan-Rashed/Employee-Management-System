package com.example.EmployeeMangementSystem.service;


import com.example.EmployeeMangementSystem.dto.LeaveRequestCreate;
import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.entity.LeaveRequest;
import com.example.EmployeeMangementSystem.repository.EmployeeRepo;
import com.example.EmployeeMangementSystem.repository.LeaveRequestRepo;
import com.example.EmployeeMangementSystem.shared.ResourceNotFound;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LeaveRequestService {
    private final EmployeeRepo employeeRepo;
    private final LeaveRequestRepo leaveRequestRepo;

    public LeaveRequestService(EmployeeRepo employeeRepo, LeaveRequestRepo leaveRequestRepo) {
        this.employeeRepo = employeeRepo;
        this.leaveRequestRepo = leaveRequestRepo;
    }

    public LeaveRequest createOneByEmployeeId(LeaveRequestCreate leaveRequestCreate, UUID employeeId){
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound(
                        "Employee with id " + employeeId + " not found"
                ));

        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employee);
        leaveRequest.setStatus("PENDING");
        leaveRequest.setStartDate(leaveRequestCreate.startDate());
        leaveRequest.setEndDate(leaveRequestCreate.endDate());
        leaveRequest.setReason(leaveRequestCreate.reason());

        leaveRequestRepo.save(leaveRequest);

        return leaveRequest;
    }

    public List<LeaveRequest> findAllByEmployeeId(UUID employeeId){
        if (!employeeRepo.existsById(employeeId)) {
            throw new ResourceNotFound("Employee with id " + employeeId + " not found");
        }
        return leaveRequestRepo.findAllByEmployeeId(employeeId);
    }
}
