package com.bootcampproject.controller;

import com.bootcampproject.dto.request.CreateBootcampRequest;
import com.bootcampproject.dto.request.UpdateBootcampRequest;
import com.bootcampproject.dto.response.GetBootcampResponse;
import com.bootcampproject.service.IBootcampService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bootcamps")
@RequiredArgsConstructor
public class BootcampController {

    private final IBootcampService bootcampService;

    @PostMapping
    public ResponseEntity<GetBootcampResponse> create(@Valid @RequestBody CreateBootcampRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bootcampService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetBootcampResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bootcampService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<GetBootcampResponse>> getAll() {
        return ResponseEntity.ok(bootcampService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GetBootcampResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBootcampRequest request) {
        return ResponseEntity.ok(bootcampService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bootcampService.delete(id);
        return ResponseEntity.noContent().build();
    }
}