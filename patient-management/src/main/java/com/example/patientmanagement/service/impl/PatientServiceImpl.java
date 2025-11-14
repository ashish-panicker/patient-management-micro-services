package com.example.patientmanagement.service.impl;

import com.example.patientmanagement.dto.PatientDto;
import com.example.patientmanagement.model.Patient;
import com.example.patientmanagement.respository.PatientRepository;
import com.example.patientmanagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Page<PatientDto> findAll(Pageable pageable) {
        return patientRepository.findAll(pageable).map(this::toDto);
    }

    @Override
    public Optional<PatientDto> findById(UUID id) {
        return patientRepository.findById(id).map(this::toDto);
    }

    @Override
    public PatientDto save(PatientDto patientDto) {
        Patient patient = toEntity(patientDto);
        return toDto(patientRepository.save(patient));
    }

    @Override
    public void deleteById(UUID id) {
        patientRepository.deleteById(id);
    }

    @Override
    public Optional<PatientDto> findByEmail(String email) {
        return patientRepository.findByEmail(email).map(this::toDto);
    }

    private Patient toEntity(PatientDto patientDto) {
        return Patient.builder()
                .id(patientDto.id())
                .name(patientDto.name())
                .email(patientDto.email())
                .phone(patientDto.phone())
                .address(patientDto.address())
                .dateOfBirth(patientDto.dateOfBirth())
                .registrationDate(patientDto.registrationDate())
                .build();
    }

    private PatientDto toDto(Patient patient) {
        return new PatientDto(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getAddress(),
                patient.getDateOfBirth(),
                patient.getRegistrationDate()
        );
    }

}
