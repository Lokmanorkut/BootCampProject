package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.response.GetApplicantResponse;
import java.util.List;

public interface IApplicantService {
    GetApplicantResponse create(CreateApplicantRequest request);
    GetApplicantResponse getById(Long id);
    List<GetApplicantResponse> getAll();
    void delete(Long id);
}