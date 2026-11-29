package com.sharshdeep.exception;

import com.sharshdeep.dto.response.ExceptionResponseDTO;
import com.sharshdeep.dto.response.ValidationExceptionResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionResponseDTO> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,HttpServletRequest request){

        Map<String,String> fieldErrors= new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error->
                        fieldErrors.put(error.getField(),error.getDefaultMessage()));

        ValidationExceptionResponseDTO exceptionResponse=
                new ValidationExceptionResponseDTO(
                        "Validation Failed",
                        HttpStatus.BAD_REQUEST.getReasonPhrase(),
                        HttpStatus.BAD_REQUEST.value(),
                        LocalDateTime.now(),
                        request.getRequestURI(),
                        fieldErrors
                );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponse);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponseDTO> handleDuplicateResourceException(
            DuplicateResourceException ex,HttpServletRequest request){

        ExceptionResponseDTO exceptionResponse=
                new ExceptionResponseDTO(
                        ex.getMessage(),
                        HttpStatus.CONFLICT.getReasonPhrase(),
                        HttpStatus.CONFLICT.value(),
                        LocalDateTime.now(),
                        request.getRequestURI()
                );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponseDTO> handleResourceNotFoundException
            (ResourceNotFoundException ex, HttpServletRequest request){

        ExceptionResponseDTO exceptionResponse=
                new ExceptionResponseDTO(
                        ex.getMessage(),
                        HttpStatus.NOT_FOUND.getReasonPhrase(),
                        HttpStatus.NOT_FOUND.value(),
                        LocalDateTime.now(),
                        request.getRequestURI()
                        );
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionResponse);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponseDTO> handleRuntimeException(RuntimeException ex , HttpServletRequest request){

        ExceptionResponseDTO exceptionResponse=
                new ExceptionResponseDTO(
                        ex.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        LocalDateTime.now(),
                        request.getRequestURI()
                );

        return ResponseEntity
                .status(500)
                .body(exceptionResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponseDTO> handleGenericException(Exception ex, HttpServletRequest request){

        ExceptionResponseDTO exceptionResponse=
                new ExceptionResponseDTO(
                        ex.getMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        LocalDateTime.now(),
                        request.getRequestURI()
                );


        return ResponseEntity
                .status(500).body(exceptionResponse);
    }
}
