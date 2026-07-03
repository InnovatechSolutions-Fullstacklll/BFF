package com.Inovatech.bff_gateway.dto.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Representa un proyecto registrado en el sistema.")
public class ProjectResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(
            description = "Nombre del proyecto.",
            example = "Sistema InovaTech"
    )
    private String nombre;

    @Schema(
            description = "Área del proyecto.",
            example = "Tecnología"
    )
    private String area;

    @Schema(
            description = "Estado actual.",
            example = "Activo"
    )
    private String estado;

    @Schema(
            description = "Tecnología principal utilizada.",
            example = "Spring Boot"
    )
    private String tecnologia;

    @Schema(
            description = "Lista de integrantes del proyecto."
    )
    private List<String> integrantes;

}