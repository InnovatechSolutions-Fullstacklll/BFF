package com.Inovatech.bff_gateway.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Credenciales utilizadas para autenticarse en el sistema.")
public class LoginRequest {

    @Schema(
            description = "Correo electrónico del usuario.",
            example = "camilo@test.com"
    )
    private String email;

    @Schema(
            description = "Contraseña del usuario.",
            example = "123456"
    )
    private String clave1;

}