package com.example.patientmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record PatientDto(
        @Schema(example = "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee", nullable = true, description = "Patient ID")
        UUID id,

        @NotEmpty
        @Schema(example = "John Doe", nullable = false, description = "Patient name")
        String name,

        @Email
        @NotEmpty
        @Schema(example = "name@domain.com", nullable = false, description = "Patient email")
        String email,

        @NotEmpty
        @Schema(example = "8889995522", nullable = false, description = "Patient phone number")
        String phone,

        @NotEmpty
        @Schema(example = "Main Street, 13th Avenue", nullable = false, description = "Patient address")
        String address,

        @Schema(example = "2022-01-01", nullable = false, description = "Patient date of birth")
        LocalDate dateOfBirth,

        @NotNull
        @Schema(example = "2022-01-01", nullable = false, description = "Patient registration date")
        LocalDate registrationDate
) {
}
