package com.Inovatech.bff_gateway.dto.response;

import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@Schema(description = "Dashboard administrativo con estadísticas avanzadas.")
public class AdminDashboardResponse {

    @Schema(example = "18")
    private Integer totalUsuarios;

    @Schema(example = "3")
    private Integer totalAdmins;

    @Schema(example = "2")
    private Integer totalMasters;

    @Schema(example = "13")
    private Integer totalDevelopers;

    @Schema(example = "6")
    private Integer totalProyectos;

    @Schema(example = "4")
    private Integer proyectosActivos;

    @Schema(example = "1")
    private Integer proyectosFinalizados;

    @Schema(example = "1")
    private Integer proyectosPendientes;

    @Schema(example = "4")
    private Integer totalMetricas;

    @Schema(
            description = "Promedio de integrantes por proyecto.",
            example = "3.5"
    )
    private Double promedioIntegrantesPorProyecto;

    @Schema(description = "Usuarios enriquecidos.")
    private List<UserDashboardResponse> usuarios;

    @Schema(description = "Listado de proyectos.")
    private List<ProjectResponse> proyectos;

    @Schema(description = "Listado de métricas.")
    private List<MetricResponse> metricas;

}