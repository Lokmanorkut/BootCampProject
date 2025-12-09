package com.bootcampproject.service.impl;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.core.security.JwtService;
import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.request.LoginRequest;
import com.bootcampproject.dto.response.LoginResponse;
import com.bootcampproject.entity.Applicant;
import com.bootcampproject.entity.Employee;
import com.bootcampproject.entity.Instructor;
import com.bootcampproject.entity.User;
import com.bootcampproject.mapper.ApplicantMapper;
import com.bootcampproject.mapper.EmployeeMapper;
import com.bootcampproject.mapper.InstructorMapper;
import com.bootcampproject.repository.ApplicantRepository;
import com.bootcampproject.repository.EmployeeRepository;
import com.bootcampproject.repository.InstructorRepository;
import com.bootcampproject.repository.UserRepository;
import com.bootcampproject.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {

    private final UserRepository userRepository;
    private final ApplicantRepository applicantRepository;
    private final InstructorRepository instructorRepository;
    private final EmployeeRepository employeeRepository;
    private final ApplicantMapper applicantMapper;
    private final InstructorMapper instructorMapper;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    @Override
    public LoginResponse registerApplicant(CreateApplicantRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }
        if (userRepository.existsByNationalityIdentity(request.getNationalityIdentity())) {
            throw new BusinessException("National identity already exists");
        }

        Applicant applicant = applicantMapper.toEntity(request);
        String salt = generateSalt();
        applicant.setPasswordSalt(salt);
        applicant.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Applicant saved = applicantRepository.save(applicant);
        UserDetails userDetails = userDetailsService.loadUserByUsername(saved.getEmail());
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token, saved.getEmail(), saved.getRole());
    }

    @Override
    public LoginResponse registerInstructor(CreateInstructorRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }
        if (userRepository.existsByNationalityIdentity(request.getNationalityIdentity())) {
            throw new BusinessException("National identity already exists");
        }

        Instructor instructor = instructorMapper.toEntity(request);
        String salt = generateSalt();
        instructor.setPasswordSalt(salt);
        instructor.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Instructor saved = instructorRepository.save(instructor);
        UserDetails userDetails = userDetailsService.loadUserByUsername(saved.getEmail());
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token, saved.getEmail(), saved.getRole());
    }

    @Override
    public LoginResponse registerEmployee(CreateEmployeeRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }
        if (userRepository.existsByNationalityIdentity(request.getNationalityIdentity())) {
            throw new BusinessException("National identity already exists");
        }

        Employee employee = employeeMapper.toEntity(request);
        String salt = generateSalt();
        employee.setPasswordSalt(salt);
        employee.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Employee saved = employeeRepository.save(employee);
        UserDetails userDetails = userDetailsService.loadUserByUsername(saved.getEmail());
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token, saved.getEmail(), saved.getRole());
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BusinessException("Invalid email or password"));

        // Verify password with salt
        String passwordWithSalt = request.getPassword() + user.getPasswordSalt();
        if (!passwordEncoder.matches(passwordWithSalt, user.getPasswordHash())) {
            throw new BusinessException("Invalid email or password");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        user.getPasswordHash()
                )
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token, user.getEmail(), user.getRole());
    }

    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}