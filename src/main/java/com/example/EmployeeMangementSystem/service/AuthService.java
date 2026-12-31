package com.example.EmployeeMangementSystem.service;


import com.example.EmployeeMangementSystem.dto.SignupRequest;
import com.example.EmployeeMangementSystem.entity.Employee;
import com.example.EmployeeMangementSystem.entity.UserAccount;
import com.example.EmployeeMangementSystem.repository.EmployeeRepo;
import com.example.EmployeeMangementSystem.repository.UserAccountRepo;
import com.example.EmployeeMangementSystem.shared.ResourceNotFound;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final EmployeeRepo employeeRepo;
    private final UserAccountRepo userAccountRepo;
    private final PasswordEncoder passwordEncoder;
    public AuthService(EmployeeRepo employeeRepo, UserAccountRepo userAccountRepo, PasswordEncoder passwordEncoder) {
        this.employeeRepo = employeeRepo;
        this.userAccountRepo = userAccountRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public void signup(SignupRequest request){
        Employee employee = employeeRepo.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFound(
                        "Employee with id " + request.employeeId() + " not found"
                ));

        UserAccount userAccount = new UserAccount();
        userAccount.setEmployee(employee);
        userAccount.setUsername(request.username());
        userAccount.setPassword(passwordEncoder.encode(request.password()));

        userAccountRepo.save(userAccount);
    }
}
