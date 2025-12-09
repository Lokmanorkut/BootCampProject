package com.bootcampproject.service.impl;

import com.bootcampproject.businessrules.ApplicantBusinessRules;
import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.response.GetApplicantResponse;
import com.bootcampproject.entity.Applicant;
import com.bootcampproject.mapper.ApplicantMapper;
import com.bootcampproject.repository.ApplicantRepository;
import com.bootcampproject.service.IApplicantService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicantServiceImpl implements IApplicantService {

    private final ApplicantRepository applicantRepository;
    private final ApplicantMapper applicantMapper;
    private final ApplicantBusinessRules businessRules;
    private final PasswordEncoder passwordEncoder;

    @Override
    public GetApplicantResponse create(CreateApplicantRequest request) {
        businessRules.checkIfApplicantExistsByNationalId(request.getNationalityIdentity());

        Applicant applicant = applicantMapper.toEntity(request);
        String salt = generateSalt();
        applicant.setPasswordSalt(salt);
        applicant.setPasswordHash(passwordEncoder.encode(request.getPassword() + salt));

        Applicant saved = applicantRepository.save(applicant);
        return applicantMapper.toResponse(saved);
    }

    @Override
    public GetApplicantResponse getById(Long id) {
        Applicant applicant = applicantRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Applicant not found with ID: " + id));
        return applicantMapper.toResponse(applicant);
    }

    @Override
    public List<GetApplicantResponse> getAll() {
        return applicantRepository.findAll().stream()
                .map(applicantMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        businessRules.checkIfApplicantExists(id);
        applicantRepository.deleteById(id);
    }

    private String generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}