package com.bootcampproject.service.impl;

import com.bootcampproject.businessrules.BootcampBusinessRules;
import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateBootcampRequest;
import com.bootcampproject.dto.request.UpdateBootcampRequest;
import com.bootcampproject.dto.response.GetBootcampResponse;
import com.bootcampproject.entity.Bootcamp;
import com.bootcampproject.mapper.BootcampMapper;
import com.bootcampproject.repository.BootcampRepository;
import com.bootcampproject.service.IBootcampService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BootcampServiceImpl implements IBootcampService {

    private final BootcampRepository bootcampRepository;
    private final BootcampMapper bootcampMapper;
    private final BootcampBusinessRules businessRules;

    @Override
    public GetBootcampResponse create(CreateBootcampRequest request) {
        businessRules.checkIfStartDateIsBeforeEndDate(request.getStartDate(), request.getEndDate());
        businessRules.checkIfBootcampNameIsUnique(request.getName());
        businessRules.checkIfInstructorExists(request.getInstructorId());

        Bootcamp bootcamp = bootcampMapper.toEntity(request);
        Bootcamp saved = bootcampRepository.save(bootcamp);
        return bootcampMapper.toResponse(saved);
    }

    @Override
    public GetBootcampResponse getById(Long id) {
        Bootcamp bootcamp = bootcampRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Bootcamp not found with ID: " + id));
        return bootcampMapper.toResponse(bootcamp);
    }

    @Override
    public List<GetBootcampResponse> getAll() {
        return bootcampRepository.findAll().stream()
                .map(bootcampMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GetBootcampResponse update(Long id, UpdateBootcampRequest request) {
        Bootcamp bootcamp = bootcampRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Bootcamp not found with ID: " + id));

        businessRules.checkIfStartDateIsBeforeEndDate(request.getStartDate(), request.getEndDate());
        businessRules.checkIfBootcampNameIsUniqueForUpdate(request.getName(), id);
        businessRules.checkIfInstructorExists(request.getInstructorId());

        bootcampMapper.updateEntity(request, bootcamp);
        Bootcamp updated = bootcampRepository.save(bootcamp);
        return bootcampMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        businessRules.checkIfBootcampExists(id);
        bootcampRepository.deleteById(id);
    }
}
