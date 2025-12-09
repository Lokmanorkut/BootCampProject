package com.bootcampproject.controller;

import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.request.LoginRequest;
import com.bootcampproject.dto.response.LoginResponse;
import com.bootcampproject.service.IAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/register/applicant")
    public ResponseEntity<LoginResponse> registerApplicant(@Valid @RequestBody CreateApplicantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerApplicant(request));
    }

    @PostMapping("/register/instructor")
    public ResponseEntity<LoginResponse> registerInstructor(@Valid @RequestBody CreateInstructorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerInstructor(request));
    }

    @PostMapping("/register/employee")
    public ResponseEntity<LoginResponse> registerEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerEmployee(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
