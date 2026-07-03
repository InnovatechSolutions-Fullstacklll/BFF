package com.Inovatech.bff_gateway.dto.role;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Rol asociado a un usuario.")
public class RoleResponse {

    @Schema(
            description = "Correo del usuario.",
            example = "camilo@test.com"
    )
    private String email;

    @Schema(
            description = "Rol asignado.",
            example = "ADMIN"
    )
    private String role;

}