package com.bootcampproject.controller;

import com.bootcampproject.dto.request.CreateBlacklistRequest;
import com.bootcampproject.dto.response.GetBlacklistResponse;
import com.bootcampproject.service.IBlacklistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/blacklist")
@RequiredArgsConstructor
public class BlacklistController {

    private final IBlacklistService blacklistService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<GetBlacklistResponse> create(@Valid @RequestBody CreateBlacklistRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(blacklistService.create(request));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<GetBlacklistResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(blacklistService.getById(id));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<List<GetBlacklistResponse>> getAll() {
        return ResponseEntity.ok(blacklistService.getAll());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'EMPLOYEE')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        blacklistService.delete(id);
        return ResponseEntity.noContent().build();
    }
}