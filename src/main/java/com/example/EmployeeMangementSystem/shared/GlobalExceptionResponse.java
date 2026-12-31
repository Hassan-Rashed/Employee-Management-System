package com.example.EmployeeMangementSystem.shared;


import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@ControllerAdvice
public class GlobalExceptionResponse {
    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<GlobalResponse<List<ErrorItem>>> handleNoResourceException(ResourceNotFound ex) {
        List<ErrorItem> errors = List.of(new ErrorItem(ex.getMessage()));
        GlobalResponse globalResponse = new GlobalResponse<>(errors);
        return new ResponseEntity<>(globalResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GlobalResponse<?>> handleValidationException(MethodArgumentNotValidException ex) {
        var errors = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> new ErrorItem(err.getField() + " " + err.getDefaultMessage()))
                .toList();

        return new ResponseEntity<>(new GlobalResponse<>(errors), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<GlobalResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        List<ErrorItem> errors = List.of(
                new ErrorItem("Invalid format for parameter '" + ex.getName() + "': expected a valid UUID")
        );
        return new ResponseEntity<>(new GlobalResponse<>(errors), HttpStatus.BAD_REQUEST);
    }

}
