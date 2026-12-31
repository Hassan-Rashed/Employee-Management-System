package com.example.EmployeeMangementSystem.service;


import com.example.EmployeeMangementSystem.dto.DepartmentCreate;
import com.example.EmployeeMangementSystem.entity.Department;
import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.repository.DepartmentRepo;
import com.example.EmployeeMangementSystem.shared.ResourceNotFound;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentService {
    private final DepartmentRepo departmentRepo;

    public DepartmentService(DepartmentRepo departmentRepo) {
        this.departmentRepo = departmentRepo;
    }

    public List<Department> findAllDepartments(){
        return departmentRepo.findAll();
    }

    public Department findById(UUID departmentId){
        Department department =  departmentRepo.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFound(
                        "Department with id " + departmentId + " not found"
                ));
        return department;
    }


    public Department createOne(DepartmentCreate departmentCreate) {
        Department department = new Department();
        department.setName(departmentCreate.name());

        departmentRepo.save(department);
        return department;
    }

    public void deleteById(UUID departmentId) {
        departmentRepo.deleteById(departmentId);
    }


}
