package com.example.patientmanagement.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;

public record ResponseDto(

        @Schema(example = "200", description = "HTTP Status Code", nullable = false)
        HttpStatus status,

        @Schema(example = "Patient details found", description = "Response message", nullable = false)
        String message,

        @Schema(example = "Patient details", description = "Response data", nullable = false, contentEncoding = "application/json", type = "object")
        Object data) {
}
