package com.example.EmployeeMangementSystem.controller;


import com.example.EmployeeMangementSystem.dto.EmployeeCreate;
import com.example.EmployeeMangementSystem.dto.EmployeeUpdate;
import com.example.EmployeeMangementSystem.dto.LeaveRequestCreate;
import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.entity.LeaveRequest;
import com.example.EmployeeMangementSystem.service.EmployeeService;
import com.example.EmployeeMangementSystem.service.LeaveRequestService;
import com.example.EmployeeMangementSystem.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

   private final EmployeeService employeeService;
   private final LeaveRequestService leaveRequestService;

    public EmployeeController(EmployeeService employeeService, LeaveRequestService leaveRequestService) {
        this.employeeService = employeeService;
        this.leaveRequestService = leaveRequestService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Employee>>> findAllEmployees(){
        List<Employee> employees = employeeService.findAllEmployees();
        GlobalResponse globalResponse = new GlobalResponse<>(employees);
        return new ResponseEntity<>(globalResponse, HttpStatus.OK);
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> findEmployeeById(@PathVariable @Valid UUID employeeId){
        Employee employee = employeeService.findById(employeeId);
        GlobalResponse globalResponse = new GlobalResponse<>(employee);
        return new ResponseEntity<>(globalResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Employee>> createOne(@RequestBody @Valid EmployeeCreate employee){
        Employee newEmployee = employeeService.createOne(employee);
        return new ResponseEntity<>(new GlobalResponse<>(newEmployee), HttpStatus.CREATED);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID employeeId){
        employeeService.deleteById(employeeId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<GlobalResponse<Employee>> updateById(
           @PathVariable UUID employeeId,
           @RequestBody EmployeeUpdate employee){

        Employee newEmployee = employeeService.updateById(employeeId,employee);
        return new ResponseEntity<>(new GlobalResponse<>(newEmployee), HttpStatus.OK);
    }


    @PostMapping("/{employeeId}/leave-request")
    public ResponseEntity<GlobalResponse<LeaveRequest>> createLeaveRequest(
            @RequestBody @Valid LeaveRequestCreate leaveRequestCreate,
            @PathVariable UUID employeeId){
        LeaveRequest newLeaveRequest = leaveRequestService.createOneByEmployeeId(leaveRequestCreate,employeeId);
        return new ResponseEntity<>(new GlobalResponse<>(newLeaveRequest), HttpStatus.CREATED);
    }


    @GetMapping("/{employeeId}/leave-request")
    public ResponseEntity<GlobalResponse<List<LeaveRequest>>> leaveRequestsByEmployeeId(@PathVariable UUID employeeId){
        List<LeaveRequest> newLeaveRequest = leaveRequestService.findAllByEmployeeId(employeeId);
        return new ResponseEntity<>(new GlobalResponse<>(newLeaveRequest), HttpStatus.OK);
    }




}
