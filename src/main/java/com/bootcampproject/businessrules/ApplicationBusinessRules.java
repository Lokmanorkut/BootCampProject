package com.bootcampproject.businessrules;

import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.entity.Application;
import com.bootcampproject.entity.ApplicationState;
import com.bootcampproject.entity.Bootcamp;
import com.bootcampproject.repository.ApplicationRepository;
import com.bootcampproject.repository.BlacklistRepository;
import com.bootcampproject.repository.BootcampRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApplicationBusinessRules {

    private final ApplicationRepository applicationRepository;
    private final BlacklistRepository blacklistRepository;
    private final BootcampRepository bootcampRepository;
    private final BootcampBusinessRules bootcampBusinessRules;

    public void checkIfApplicantAlreadyAppliedToBootcamp(Long applicantId, Long bootcampId) {
        if (applicationRepository.existsByApplicantIdAndBootcampId(applicantId, bootcampId)) {
            throw new BusinessException("This applicant has already applied to this bootcamp");
        }
    }

    public void checkIfBootcampIsActive(Long bootcampId) {
        Bootcamp bootcamp = bootcampRepository.findById(bootcampId)
                .orElseThrow(() -> new BusinessException("Bootcamp not found"));
        bootcampBusinessRules.checkIfBootcampIsOpenForApplication(bootcamp);
    }

    public void checkIfApplicantIsBlacklisted(Long applicantId) {
        if (blacklistRepository.existsByApplicantId(applicantId)) {
            throw new BusinessException("Blacklisted applicants cannot apply");
        }
    }

    public void checkIfStatusTransitionIsValid(ApplicationState currentState, ApplicationState newState) {
        // Define valid transitions
        boolean isValid = switch (currentState) {
            case PENDING -> newState == ApplicationState.IN_REVIEW ||
                    newState == ApplicationState.CANCELLED;
            case IN_REVIEW -> newState == ApplicationState.APPROVED ||
                    newState == ApplicationState.REJECTED ||
                    newState == ApplicationState.CANCELLED;
            case APPROVED -> newState == ApplicationState.CANCELLED;
            case REJECTED -> false;
            case CANCELLED -> false;
        };

        if (!isValid) {
            throw new BusinessException(
                    "Invalid status transition from " + currentState + " to " + newState
            );
        }
    }

    public void checkIfApplicationExists(Long applicationId) {
        if (!applicationRepository.existsById(applicationId)) {
            throw new BusinessException("Application not found with ID: " + applicationId);
        }
    }
}