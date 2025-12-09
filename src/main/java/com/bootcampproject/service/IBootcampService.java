package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateBootcampRequest;
import com.bootcampproject.dto.request.UpdateBootcampRequest;
import com.bootcampproject.dto.response.GetBootcampResponse;
import java.util.List;

public interface IBootcampService {
    GetBootcampResponse create(CreateBootcampRequest request);
    GetBootcampResponse getById(Long id);
    List<GetBootcampResponse> getAll();
    GetBootcampResponse update(Long id, UpdateBootcampRequest request);
    void delete(Long id);
}
