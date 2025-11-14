package com.example.patientmanagement.controller;

import com.example.patientmanagement.dto.PatientDto;
import com.example.patientmanagement.exception.ResourceNotFoundException;
import com.example.patientmanagement.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientDto> create(@Valid @RequestBody PatientDto patientDto) {
        PatientDto saved = patientService.save(patientDto);
        return ResponseEntity.status(201).body(saved);
    }

    @GetMapping
    public ResponseEntity<Page<PatientDto>> findPatients(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientDto> result = patientService.findAll(pageable);
        if (result.hasContent()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDto> findById(@PathVariable UUID id) {
        Optional<PatientDto> result = patientService.findById(id);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        throw new ResourceNotFoundException("Patient not found");
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<PatientDto> findByEmail(@PathVariable String email) {
        Optional<PatientDto> result = patientService.findByEmail(email);
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        }
        throw new ResourceNotFoundException("Patient not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable UUID id) {
        patientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientDto> update(@PathVariable UUID id, @Valid @RequestBody PatientDto patientDto) {
        patientService.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        PatientDto updated = patientService.save(patientDto);
        return ResponseEntity.ok(updated);
    }
}
