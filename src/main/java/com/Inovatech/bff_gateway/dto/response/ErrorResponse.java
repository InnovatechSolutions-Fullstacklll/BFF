package com.Inovatech.bff_gateway.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@Schema(description = "Respuesta estándar para errores del sistema.")
public class ErrorResponse {
    @Schema(
            description = "Fecha y hora del error.",
            example = "2026-07-03T15:30:25"
    )
    private LocalDateTime timestamp;

    @Schema(
            description = "Código HTTP.",
            example = "404"
    )
    private int status;

    @Schema(
            description = "Descripción del error.",
            example = "Usuario no encontrado"
    )
    private String error;

}





