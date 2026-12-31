package com.example.EmployeeMangementSystem.dto;

import com.example.EmployeeMangementSystem.entity.Employee;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;


@Getter
@Setter
public class EmployeeCreate {
    @NotNull(message = "first name is required")
    @Size(min = 2, max = 50, message = "min is 2 characters and max is 50 characters")
    String firstName;

    @NotNull(message = "last name is required")
    @Size(min = 2, max = 50, message = "min is 2 characters and max is 50 characters")
    String lastName;

    @NotNull(message = "email is required")
     String email;

    @NotNull(message = "phone number is required")
     String phoneNumber;

    @NotNull(message = "hire date is required")
    @PastOrPresent(message = "Hire date cannot be in the future")
    LocalDate hireDate;

    @NotNull(message = "position is required")
    @Size(min = 2, max = 50, message = "min is 2 characters and max is 50 characters")
    String position;

    @NotNull(message = "departmentId is required")
    UUID departmentId;
}
