package com.bootcampproject.service.impl;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.response.GetEmployeeResponse;
import com.bootcampproject.entity.Employee;
import com.bootcampproject.mapper.EmployeeMapper;
import com.bootcampproject.repository.EmployeeRepository;
import com.bootcampproject.service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements IEmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public GetEmployeeResponse create(CreateEmployeeRequest request) {
        Employee employee = employeeMapper.toEntity(request);
        String salt = generateSalt();
        employee.setPasswordSalt(salt);
        employee.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Employee saved = employeeRepository.save(employee);
        return employeeMapper.toResponse(saved);
    }

    @Override
    public GetEmployeeResponse getById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Employee not found with ID: " + id));
        return employeeMapper.toResponse(employee);
    }

    @Override
    public List<GetEmployeeResponse> getAll() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new BusinessException("Employee not found with ID: " + id);
        }
        employeeRepository.deleteById(id);
    }

    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}