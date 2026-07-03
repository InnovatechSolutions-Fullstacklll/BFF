package com.Inovatech.bff_gateway.dto.response;

import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@Schema(description = "Perfil completo de un usuario junto con sus proyectos.")
public class ProfileResponse {

    @Schema(
            description = "Identificador del usuario.",
            example = "1"
    )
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
            description = "Rol asignado.",
            example = "ADMIN"
    )
    private String role;

    @Schema(
            description = "Cantidad de proyectos donde participa.",
            example = "4"
    )
    private Integer cantidadProyectos;

    @Schema(
            description = "Proyectos asociados al usuario."
    )
    private List<ProjectResponse> proyectos;

}