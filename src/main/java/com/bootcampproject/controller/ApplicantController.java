package com.bootcampproject.controller;

import com.bootcampproject.dto.request.CreateApplicantRequest;
import com.bootcampproject.dto.response.GetApplicantResponse;
import com.bootcampproject.service.IApplicantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applicants")
@RequiredArgsConstructor
public class ApplicantController {

    private final IApplicantService applicantService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<GetApplicantResponse> create(@Valid @RequestBody CreateApplicantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicantService.create(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<GetApplicantResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(applicantService.getById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<List<GetApplicantResponse>> getAll() {
        return ResponseEntity.ok(applicantService.getAll());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        applicantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}