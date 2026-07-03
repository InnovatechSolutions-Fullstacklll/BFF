package com.Inovatech.bff_gateway.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Respuesta devuelta por el servicio de autenticación.")
public class LoginResponse {

    @Schema(
            description = "JWT generado luego de una autenticación exitosa.",
            example = "eyJhbGciOiJIUzI1NiJ9..."
    )
    private String token;

    @Schema(
            description = "Mensaje informativo del proceso.",
            example = "Login exitoso."
    )
    private String message;

}