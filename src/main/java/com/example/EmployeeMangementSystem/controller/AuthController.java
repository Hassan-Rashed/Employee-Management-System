package com.example.EmployeeMangementSystem.controller;

import com.example.EmployeeMangementSystem.dto.SignupRequest;
import com.example.EmployeeMangementSystem.service.AuthService;
import com.example.EmployeeMangementSystem.shared.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<GlobalResponse<String> > signup(@RequestBody @Valid SignupRequest signupRequest){
        authService.signup(signupRequest);
        return new ResponseEntity<>(new GlobalResponse<>("Signed Up"), HttpStatus.CREATED);
    }
}
