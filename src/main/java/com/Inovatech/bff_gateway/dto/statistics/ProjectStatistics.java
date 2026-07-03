package com.Inovatech.bff_gateway.dto.statistics;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Estadísticas generales de proyectos.")
public class ProjectStatistics {

    @Schema(example = "6")
    private int totalProyectos;

    @Schema(example = "4")
    private int proyectosActivos;

    @Schema(example = "1")
    private int proyectosPendientes;

    @Schema(example = "1")
    private int proyectosFinalizados;

    @Schema(
            description = "Promedio de integrantes por proyecto.",
            example = "3.5"
    )
    private double promedioIntegrantes;

}