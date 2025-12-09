package com.bootcampproject.service.impl;

import com.bootcampproject.businessrules.ApplicationBusinessRules;
import com.bootcampproject.businessrules.ApplicantBusinessRules;
import com.bootcampproject.businessrules.BootcampBusinessRules;
import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateApplicationRequest;
import com.bootcampproject.dto.request.UpdateApplicationRequest;
import com.bootcampproject.dto.response.GetApplicationResponse;
import com.bootcampproject.entity.Application;
import com.bootcampproject.mapper.ApplicationMapper;
import com.bootcampproject.repository.ApplicationRepository;
import com.bootcampproject.service.IApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements IApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;
    private final ApplicationBusinessRules applicationBusinessRules;
    private final ApplicantBusinessRules applicantBusinessRules;
    private final BootcampBusinessRules bootcampBusinessRules;

    @Override
    public GetApplicationResponse create(CreateApplicationRequest request) {
        // Validate applicant exists
        applicantBusinessRules.checkIfApplicantExists(request.getApplicantId());

        // Validate bootcamp exists
        bootcampBusinessRules.checkIfBootcampExists(request.getBootcampId());

        // Check if applicant is blacklisted
        applicationBusinessRules.checkIfApplicantIsBlacklisted(request.getApplicantId());

        // Check if applicant already applied to this bootcamp
        applicationBusinessRules.checkIfApplicantAlreadyAppliedToBootcamp(
                request.getApplicantId(),
                request.getBootcampId()
        );

        // Check if bootcamp is active
        applicationBusinessRules.checkIfBootcampIsActive(request.getBootcampId());

        Application application = applicationMapper.toEntity(request);
        Application saved = applicationRepository.save(application);
        return applicationMapper.toResponse(saved);
    }

    @Override
    public GetApplicationResponse getById(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Application not found with ID: " + id));
        return applicationMapper.toResponse(application);
    }

    @Override
    public List<GetApplicationResponse> getAll() {
        return applicationRepository.findAll().stream()
                .map(applicationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GetApplicationResponse update(Long id, UpdateApplicationRequest request) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Application not found with ID: " + id));

        // Validate status transition
        applicationBusinessRules.checkIfStatusTransitionIsValid(
                application.getApplicationState(),
                request.getApplicationState()
        );

        application.setApplicationState(request.getApplicationState());
        Application updated = applicationRepository.save(application);
        return applicationMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        applicationBusinessRules.checkIfApplicationExists(id);
        applicationRepository.deleteById(id);
    }
}
