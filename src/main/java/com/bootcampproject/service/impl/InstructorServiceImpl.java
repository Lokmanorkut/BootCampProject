package com.bootcampproject.service.impl;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.response.GetInstructorResponse;
import com.bootcampproject.entity.Instructor;
import com.bootcampproject.mapper.InstructorMapper;
import com.bootcampproject.repository.InstructorRepository;
import com.bootcampproject.service.IInstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements IInstructorService {

    private final InstructorRepository instructorRepository;
    private final InstructorMapper instructorMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public GetInstructorResponse create(CreateInstructorRequest request) {
        Instructor instructor = instructorMapper.toEntity(request);
        String salt = generateSalt();
        instructor.setPasswordSalt(salt);
        instructor.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Instructor saved = instructorRepository.save(instructor);
        return instructorMapper.toResponse(saved);
    }

    @Override
    public GetInstructorResponse getById(Long id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Instructor not found with ID: " + id));
        return instructorMapper.toResponse(instructor);
    }

    @Override
    public List<GetInstructorResponse> getAll() {
        return instructorRepository.findAll().stream()
                .map(instructorMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new BusinessException("Instructor not found with ID: " + id);
        }
        instructorRepository.deleteById(id);
    }

    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}