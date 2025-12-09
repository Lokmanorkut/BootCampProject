package com.bootcampproject.service;

import com.bootcampproject.dto.request.CreateEmployeeRequest;
import com.bootcampproject.dto.response.GetEmployeeResponse;
import java.util.List;

public interface IEmployeeService {
    GetEmployeeResponse create(CreateEmployeeRequest request);
    GetEmployeeResponse getById(Long id);
    List<GetEmployeeResponse> getAll();
    void delete(Long id);
}
