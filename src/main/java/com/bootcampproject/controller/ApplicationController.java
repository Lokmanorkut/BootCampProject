package com.bootcampproject.controller;

import com.bootcampproject.dto.request.CreateApplicationRequest;
import com.bootcampproject.dto.request.UpdateApplicationRequest;
import com.bootcampproject.dto.response.GetApplicationResponse;
import com.bootcampproject.service.IApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final IApplicationService applicationService;

    @PostMapping
    public ResponseEntity<GetApplicationResponse> create(@Valid @RequestBody CreateApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applicationService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetApplicationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(applicationService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<GetApplicationResponse>> getAll() {
        return ResponseEntity.ok(applicationService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GetApplicationResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateApplicationRequest request) {
        return ResponseEntity.ok(applicationService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        applicationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}