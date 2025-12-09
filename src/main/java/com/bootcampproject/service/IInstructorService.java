package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateInstructorRequest;
import com.bootcampproject.dto.response.GetInstructorResponse;
import java.util.List;

public interface IInstructorService {
    GetInstructorResponse create(CreateInstructorRequest request);
    GetInstructorResponse getById(Long id);
    List<GetInstructorResponse> getAll();
    void delete(Long id);
}