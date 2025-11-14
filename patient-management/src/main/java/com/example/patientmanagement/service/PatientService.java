package com.example.patientmanagement.service;

import com.example.patientmanagement.dto.PatientDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PatientService {

    Page<PatientDto> findAll(Pageable pageable);

    Optional<PatientDto> findById(UUID id);

    PatientDto save(PatientDto patientDto);

    void deleteById(UUID id);

    Optional<PatientDto> findByEmail(String email);
}
