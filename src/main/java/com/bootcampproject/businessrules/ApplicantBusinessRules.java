package com.bootcampproject.businessrules;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.repository.ApplicantRepository;
import com.bootcampproject.repository.BlacklistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicantBusinessRules {

    private final ApplicantRepository applicantRepository;
    private final BlacklistRepository blacklistRepository;

    public void checkIfApplicantExistsByNationalId(String nationalId) {
        if (applicantRepository.findByNationalityIdentity(nationalId).isPresent()) {
            throw new BusinessException("An applicant with this national ID already exists");
        }
    }

    public void checkIfApplicantIsBlacklisted(Long applicantId) {
        if (blacklistRepository.existsByApplicantId(applicantId)) {
            throw new BusinessException("This applicant is blacklisted and cannot apply");
        }
    }

    public void checkIfApplicantExists(Long applicantId) {
        if (!applicantRepository.existsById(applicantId)) {
            throw new BusinessException("Applicant not found with ID: " + applicantId);
        }
    }
}