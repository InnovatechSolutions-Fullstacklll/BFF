package com.Inovatech.bff_gateway.dto.register;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Usuario obtenido desde el microservicio Register.")
public class UserResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(
            description = "Nombre del usuario.",
            example = "Camilo"
    )
    private String nombre;

    @Schema(
            description = "Correo electrónico.",
            example = "camilo@test.com"
    )
    private String email;

    @Schema(
            description = "Rol almacenado en Register.",
            example = "ADMIN"
    )
    private String role;

}