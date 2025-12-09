package com.bootcampproject.businessrules;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.repository.BlacklistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BlacklistBusinessRules {

    private final BlacklistRepository blacklistRepository;

    public void checkIfApplicantIsAlreadyBlacklisted(Long applicantId) {
        if (blacklistRepository.existsByApplicantId(applicantId)) {
            throw new BusinessException("This applicant is already blacklisted");
        }
    }

    public void checkIfReasonIsNotEmpty(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new BusinessException("Blacklist reason cannot be empty");
        }
    }
}