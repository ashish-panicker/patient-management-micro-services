package com.example.patientmanagement.controller;

import com.example.patientmanagement.api.PatientApi;
import com.example.patientmanagement.dto.PatientDto;
import com.example.patientmanagement.dto.ResponseDto;
import com.example.patientmanagement.exception.ResourceNotFoundException;
import com.example.patientmanagement.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController implements PatientApi {

    private final PatientService patientService;

    @Override
    @PostMapping
    public ResponseEntity<ResponseDto> create(@Valid @RequestBody PatientDto patientDto) {
        PatientDto saved = patientService.save(patientDto);
        var response = new ResponseDto(HttpStatus.CREATED, "Patient created successfully", saved);
        return ResponseEntity.status(201).body(response);
    }

    @Override
    @GetMapping
    public ResponseEntity<ResponseDto> findPatients(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PatientDto> result = patientService.findAll(pageable);
        if (result.hasContent()) {
            var response = new ResponseDto(HttpStatus.OK, "Patients found", result.getContent());
            return ResponseEntity.ok(response);
        }
        var response = new ResponseDto(HttpStatus.NO_CONTENT, "No more patient data found", null);
        return ResponseEntity.ok(response);
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> findById(@PathVariable UUID id) {
        Optional<PatientDto> result = patientService.findById(id);
        if (result.isPresent()) {
            var response = new ResponseDto(HttpStatus.OK, "Patient found", result.get());
            return ResponseEntity.ok(response);
        }
        throw new ResourceNotFoundException("Patient not found");
    }

    @Override
    @GetMapping("/email/{email}")
    public ResponseEntity<ResponseDto> findByEmail(@PathVariable String email) {
        Optional<PatientDto> result = patientService.findByEmail(email);
        if (result.isPresent()) {
            var response = new ResponseDto(HttpStatus.OK, "Patient found", result.get());
            return ResponseEntity.ok(response);
        }
        throw new ResourceNotFoundException("Patient not found");
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> deleteById(@PathVariable UUID id) {
        patientService.deleteById(id);
        var response = new ResponseDto(HttpStatus.NO_CONTENT, "Patient deleted successfully", null);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }

    @Override
    @PutMapping("/{id}")
    public ResponseEntity<ResponseDto> update(@PathVariable UUID id, @Valid @RequestBody PatientDto patientDto) {
        patientService.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        PatientDto updated = patientService.save(patientDto);
        var response = new ResponseDto(HttpStatus.OK, "Patient updated successfully", updated);
        return ResponseEntity.ok(response);
    }
}
