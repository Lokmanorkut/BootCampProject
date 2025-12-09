package com.bootcampproject.service.impl;

import com.bootcampproject.businessrules.ApplicantBusinessRules;
import com.bootcampproject.businessrules.BlacklistBusinessRules;
import com.bootcampproject.core.exception.BusinessException;
import com.bootcampproject.dto.request.CreateBlacklistRequest;
import com.bootcampproject.dto.response.GetBlacklistResponse;
import com.bootcampproject.entity.Blacklist;
import com.bootcampproject.mapper.BlacklistMapper;
import com.bootcampproject.repository.BlacklistRepository;
import com.bootcampproject.service.IBlacklistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BlacklistServiceImpl implements IBlacklistService {

    private final BlacklistRepository blacklistRepository;
    private final BlacklistMapper blacklistMapper;
    private final BlacklistBusinessRules blacklistBusinessRules;
    private final ApplicantBusinessRules applicantBusinessRules;

    @Override
    public GetBlacklistResponse create(CreateBlacklistRequest request) {
        blacklistBusinessRules.checkIfReasonIsNotEmpty(request.getReason());
        blacklistBusinessRules.checkIfApplicantIsAlreadyBlacklisted(request.getApplicantId());
        applicantBusinessRules.checkIfApplicantExists(request.getApplicantId());

        Blacklist blacklist = blacklistMapper.toEntity(request);
        Blacklist saved = blacklistRepository.save(blacklist);
        return blacklistMapper.toResponse(saved);
    }

    @Override
    public GetBlacklistResponse getById(Long id) {
        Blacklist blacklist = blacklistRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Blacklist record not found with ID: " + id));
        return blacklistMapper.toResponse(blacklist);
    }

    @Override
    public List<GetBlacklistResponse> getAll() {
        return blacklistRepository.findAll().stream()
                .map(blacklistMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!blacklistRepository.existsById(id)) {
            throw new BusinessException("Blacklist record not found with ID: " + id);
        }
        blacklistRepository.deleteById(id);
    }
}