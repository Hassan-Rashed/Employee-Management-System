package com.example.EmployeeMangementSystem.service;

import com.example.EmployeeMangementSystem.dto.EmployeeCreate;
import com.example.EmployeeMangementSystem.dto.EmployeeUpdate;
import com.example.EmployeeMangementSystem.entity.Department;
import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.repository.DepartmentRepo;
import com.example.EmployeeMangementSystem.repository.EmployeeRepo;
import com.example.EmployeeMangementSystem.shared.ResourceNotFound;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final DepartmentRepo departmentRepo;

    public EmployeeService(EmployeeRepo employeeRepo, DepartmentRepo departmentRepo) {
        this.employeeRepo = employeeRepo;
        this.departmentRepo = departmentRepo;
    }

    public List<Employee> findAllEmployees(){
        return employeeRepo.findAll();
    }

   public Employee createOne(EmployeeCreate employeeCreate){

       Department department = departmentRepo.findById(employeeCreate.getDepartmentId())
               .orElseThrow(() -> new ResourceNotFound(
                       "Department with id " + employeeCreate.getDepartmentId() + " not " +
                               "found"
               ));


        Employee employee = new Employee();
        employee.setFirstName(employeeCreate.getFirstName());
        employee.setLastName(employeeCreate.getLastName());
        employee.setPhoneNumber(employeeCreate.getPhoneNumber());
        employee.setEmail(employeeCreate.getEmail());
        employee.setPosition(employeeCreate.getPosition());
        employee.setHireDate(employeeCreate.getHireDate());
        employee.setDepartment(department);

        employeeRepo.save(employee);
        return employee;
    }

    public Employee findById(UUID employeeId){
        Employee employee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound(
                        "Employee with id " + employeeId + " not found"
                ));
        return employee;
    }

    public void deleteById(UUID employeeId){
        Optional<Employee> employee = employeeRepo.findById(employeeId);
        employee.ifPresent(value -> employeeRepo.deleteById(value.getId()));
    }

    public Employee updateById(UUID employeeId, EmployeeUpdate employee){
        Employee existingEmployee = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFound(
                        "Employee with id " + employeeId + " not found"
                ));


        existingEmployee.setFirstName(employee.firstName());
        existingEmployee.setLastName(employee.lastName());
        existingEmployee.setPhoneNumber(employee.phoneNumber());
        existingEmployee.setPosition(employee.position());

        employeeRepo.save(existingEmployee);

        return existingEmployee;
    }


}
