package com.example.patientmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record PatientDto(
        UUID id,

        @NotEmpty
        String name,

        @Email
        @NotEmpty
        String email,

        String phone,

        String address,

        LocalDate dateOfBirth,

        @NotNull
        LocalDate registrationDate
) {
}
