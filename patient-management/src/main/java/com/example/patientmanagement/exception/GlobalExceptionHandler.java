package com.example.patientmanagement.exception;

import com.example.patientmanagement.dto.ResponseDto;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Handles the ResourceNotFoundException by crafting a response containing
     * an appropriate HTTP status, error message, and additional error details.
     *
     * @param ex the ResourceNotFoundException that occurred
     * @return a ResponseEntity containing a ResponseDto with the HTTP status,
     *         an error message, and a map holding error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ResponseDto> handleNotFound(ResourceNotFoundException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", ex.getMessage());
        var response = new ResponseDto(HttpStatus.NOT_FOUND, "Patient not found", body);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }


    /**
     * Handles IllegalArgumentException by constructing a response containing an appropriate
     * HTTP status, error message, and additional error details.
     *
     * @param ex the IllegalArgumentException that occurred
     * @return a ResponseEntity containing a ResponseDto with the HTTP status,
     *         an error message, and a map holding error details
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ResponseDto> handleBadRequest(IllegalArgumentException ex) {
        Map<String, String> body = new HashMap<>();
        body.put("error", ex.getMessage());
        body.put("status", HttpStatus.BAD_REQUEST.toString());
        var response = new ResponseDto(HttpStatus.BAD_REQUEST, "Invalid request", body);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }


    /**
     * Handles validation errors during request body binding by constructing a response
     * with a status, error message, and detailed error information for each invalid field.
     *
     * @param ex the exception containing details about validation errors
     * @param headers the HTTP headers present in the request
     * @param status the HTTP status to return for the error response
     * @param request the web request during which the error occurred
     * @return a ResponseEntity containing a ResponseDto with details of the validation errors,
     *         HTTP status, and additional error information
     */
    @Nullable
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  @NonNull HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  @NonNull WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        errors.put("status", status.toString());
        ex.getBindingResult().getFieldErrors().forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));
        var response = new ResponseDto(HttpStatus.BAD_REQUEST, "Invalid request", errors);
        return ResponseEntity.badRequest().body(response);
    }
}
