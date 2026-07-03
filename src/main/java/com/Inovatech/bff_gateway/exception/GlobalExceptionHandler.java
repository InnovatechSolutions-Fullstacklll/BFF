package com.Inovatech.bff_gateway.exception;

import com.Inovatech.bff_gateway.dto.response.ErrorResponse;
import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> runtime(RuntimeException ex){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(404)

                                .error(ex.getMessage())

                                .build()

                );

    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<ErrorResponse> feign(FeignException ex){

        return ResponseEntity
                .status(HttpStatus.BAD_GATEWAY)
                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(502)

                                .error("Uno de los microservicios no está disponible.")

                                .build()

                );

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> exception(Exception ex){

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(

                        ErrorResponse.builder()

                                .timestamp(LocalDateTime.now())

                                .status(500)

                                .error(ex.getMessage())

                                .build()

                );

    }

}