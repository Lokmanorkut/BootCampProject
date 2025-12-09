package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateBlacklistRequest;
import com.bootcampproject.dto.response.GetBlacklistResponse;
import java.util.List;

public interface IBlacklistService {
    GetBlacklistResponse create(CreateBlacklistRequest request);
    GetBlacklistResponse getById(Long id);
    List<GetBlacklistResponse> getAll();
    void delete(Long id);
}