package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.request.LoginRequest;
import com.bootcampproject.dto.response.LoginResponse;

public interface IAuthService {
    LoginResponse registerApplicant(CreateApplicantRequest request);
    LoginResponse registerInstructor(CreateInstructorRequest request);
    LoginResponse registerEmployee(CreateEmployeeRequest request);
    LoginResponse login(LoginRequest request);
}