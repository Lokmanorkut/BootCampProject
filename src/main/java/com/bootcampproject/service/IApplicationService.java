package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateApplicationRequest;
import com.bootcampproject.dto.request.UpdateApplicationRequest;
import com.bootcampproject.dto.response.GetApplicationResponse;
import java.util.List;

public interface IApplicationService {
    GetApplicationResponse create(CreateApplicationRequest request);
    GetApplicationResponse getById(Long id);
    List<GetApplicationResponse> getAll();
    GetApplicationResponse update(Long id, UpdateApplicationRequest request);
    void delete(Long id);
}
