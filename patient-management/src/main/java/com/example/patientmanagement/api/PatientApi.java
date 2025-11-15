package com.example.patientmanagement.api;

import com.example.patientmanagement.dto.PatientDto;
import com.example.patientmanagement.dto.ResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Patient Management", description = "Patient Management API")
public interface PatientApi {

    /**
     * Creates a new patient and saves the details into the database.
     *
     * @param patientDto The patient information to be created. It must contain valid details,
     *                   such as name, email, phone number, address, date of birth, and registration date.
     * @return A {@code ResponseEntity<ResponseDto>} containing the HTTP status, response message,
     * and any additional data if creation is successful or an error occurs.
     */
    @Operation(summary = "Create a new patient", description = "Creates a new patient and save the details into the database.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Patient created successfully",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),}),
            @ApiResponse(responseCode = "400", description = "Invalid patient data")
    })
    ResponseEntity<ResponseDto> create(
            @Parameter(description = "Valid patient information.", required = true) @Valid @RequestBody PatientDto patientDto);


    /**
     * Retrieves a paginated list of patient details.
     *
     * @param page the page number of the results to be retrieved; defaults to 0 if not specified
     * @param size the size of each page; defaults to 20 if not specified
     * @return a {@code ResponseEntity<ResponseDto>} containing the HTTP status, response message,
     * and the paginated list of patient details if available, or an appropriate HTTP status
     * if no data is found
     */
    @Operation(summary = "Find patient details", description = "Find all patient details page by page")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient details found",
                    content = {
                            @Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),
                    }
            ),
            @ApiResponse(responseCode = "204", description = "No patient data found")
    })
    ResponseEntity<ResponseDto> findPatients(
            @Parameter(description = "Page number of the result", required = true)
            @RequestParam(value = "page", defaultValue = "0") int page,

            @Parameter(description = "Size of the page", required = true)
            @RequestParam(value = "size", defaultValue = "20") int size
    );


    /**
     * Finds and retrieves the details of a patient based on the provided ID.
     *
     * @param id The unique identifier of the patient to retrieve. It must be a valid UUID.
     * @return A {@code ResponseEntity<ResponseDto>} containing the HTTP status, the response message,
     * and the patient details if found. Returns an appropriate HTTP status and message
     * if the patient is not found.
     */
    @Operation(summary = "Find patient details by id", description = "Find patient details by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient details found",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),}),
            @ApiResponse(responseCode = "404", description = "Patient not found")
    })
    ResponseEntity<ResponseDto> findById(
            @Parameter(description = "Id of the patient", required = true) @PathVariable UUID id);

    /**
     * Retrieves patient details based on the provided email address.
     *
     * @param email the email of the patient to retrieve details for; must be a valid and existing email
     * @return a {@code ResponseEntity<ResponseDto>} containing the HTTP status, the response message,
     * and the patient details if found; an appropriate HTTP status and message if no patient is found
     */
    @Operation(summary = "Find patient details by email", description = "Find patient details by email")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient details exists for the proided email id.",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),}),
            @ApiResponse(responseCode = "404", description = "Patient details not found for the provided email id.",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),})
    })
    ResponseEntity<ResponseDto> findByEmail(
            @Parameter(description = "Email of the patient") @PathVariable String email);

    /**
     * Deletes a patient based on the provided ID.
     *
     * @param id The unique identifier of the patient to be deleted. It must be a valid UUID.
     * @return A {@code ResponseEntity<ResponseDto>} containing the HTTP status and response message.
     * If the patient is deleted successfully, returns a response with a "204 No Content" status.
     * If the patient is not found, returns a response with a "404 Not Found" status.
     */
    @Operation(summary = "Delete patient by id", description = "Delete patient by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Patient deleted successfully",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),}),
            @ApiResponse(responseCode = "404", description = "Patient not found",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),})
    })
    ResponseEntity<ResponseDto> deleteById(@PathVariable UUID id);

    /**
     * Updates the details of an existing patient based on the provided patient ID and updated patient information.
     *
     * @param id The unique identifier of the patient to update. It must be a valid UUID.
     * @param patientDto The updated patient details. It must contain valid information and will be validated.
     * @return A {@code ResponseEntity<ResponseDto>} containing the HTTP status, response message, and any additional
     * data if the update is successful. Returns an appropriate HTTP status and message if the patient is not found.
     */
    @Operation(summary = "Update patient details", description = "Update patient details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient details updated successfully.",
                    content = {@Content(mediaType = "application/json", schema = @Schema(implementation = ResponseDto.class)),}),
            @ApiResponse(responseCode = "404", description = "Patient not found."),

    })
    ResponseEntity<ResponseDto> update(
            @Parameter(description = "Id of the patient") @PathVariable UUID id,
            @Parameter(description = "Patient details that need to be updated. This will be valdiated.")
            @Valid @RequestBody PatientDto patientDto);


}
