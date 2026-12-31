package com.example.EmployeeMangementSystem.controller;


import com.example.EmployeeMangementSystem.dto.DepartmentCreate;
import com.example.EmployeeMangementSystem.entity.Department;
import com.example.EmployeeMangementSystem.service.DepartmentService;
import com.example.EmployeeMangementSystem.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Department>>> findAllDepartments(){
        List<Department>  departments = departmentService.findAllDepartments();
        GlobalResponse<List<Department>> globalResponse = new GlobalResponse<>(departments);
        return new ResponseEntity<>(globalResponse, HttpStatus.OK);
    }

    @GetMapping("/{departmentId}")
    public ResponseEntity<GlobalResponse<Department>> findDepartmentById(@PathVariable @Valid UUID departmentId){
         Department department = departmentService.findById(departmentId);
       GlobalResponse globalResponse = new GlobalResponse<>(department);
        return new ResponseEntity<>(globalResponse, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Department>> createOne(@RequestBody @Valid DepartmentCreate department){
         Department newDepartment = departmentService.createOne(department);
         return new ResponseEntity<>(new GlobalResponse<>(newDepartment), HttpStatus.CREATED);
    }

    @DeleteMapping("/{departmentId}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID departmentId){
        departmentService.deleteById(departmentId);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
