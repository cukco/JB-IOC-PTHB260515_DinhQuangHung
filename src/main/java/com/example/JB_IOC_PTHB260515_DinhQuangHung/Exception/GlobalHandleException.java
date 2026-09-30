package com.example.JB_IOC_PTHB260515_DinhQuangHung.Exception;

import com.example.JB_IOC_PTHB260515_DinhQuangHung.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.MalformedParametersException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalHandleException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String,String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String,String> errors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName=((FieldError) error).getField();
            String errorMsg=((FieldError) error).getDefaultMessage();
            errors.put(fieldName,errorMsg);
        });
        log.warn("Validation failed: {}",errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(new ApiResponse<>(false,"Dữ liệu không hợp lệ",errors,"Validation failed",HttpStatus.BAD_REQUEST.value()));
    }

    @ExceptionHandler(DuplicateResourceException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ApiResponse<String>> handleDuplicateResourceException(DuplicateResourceException ex) {
        log.error("Duplicate error: {}",ex.getMessage());
        String errorMsg="Building Existed";
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(new ApiResponse<>(false,"Building Existed",null, ex.getMessage(), HttpStatus.CONFLICT.value()));
    }

    @ExceptionHandler(ResourceNotFound.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<ApiResponse<String>> handleResouceNotFound(ResourceNotFound ex) {
        log.error("Resouce not found: {}",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).
                body(new ApiResponse<>(false,"Resource Not Found",null, ex.getMessage(), HttpStatus.NOT_FOUND.value()));
    }

    @ExceptionHandler(BuildingStatus.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<ApiResponse<String>> handleBuildingStatus(BuildingStatus ex) {
        log.warn("Error: {}",ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).
                body(new ApiResponse<>(false,"Error",null, ex.getMessage(), HttpStatus.CONFLICT.value()));
    }

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<String>> hanldeRuntimeException(RuntimeException ex) {
        log.error("Runtime Exception:",ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).
                body(new ApiResponse<>(false,"System Error",null, ex.getMessage(), HttpStatus.BAD_REQUEST.value()));
    }
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ApiResponse<String>> handleException(Exception ex) {
        log.error("Massive System Error: ",ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
                body(new ApiResponse<>(false,"System Error",null, ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.value()));
    }
    }
