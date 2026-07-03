package com.Inovatech.bff_gateway.dto.response;

import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@Schema(description = "Dashboard consolidado con información agregada desde múltiples microservicios.")
public class DashboardResponse {

    @Schema(
            description = "Cantidad total de usuarios registrados.",
            example = "18"
    )
    private Integer totalUsuarios;

    @Schema(
            description = "Cantidad total de administradores.",
            example = "3"
    )
    private Integer totalAdmins;

    @Schema(
            description = "Cantidad total de usuarios Master.",
            example = "2"
    )
    private Integer totalMasters;

    @Schema(
            description = "Cantidad total de desarrolladores.",
            example = "13"
    )
    private Integer totalDevelopers;

    @Schema(
            description = "Cantidad total de proyectos.",
            example = "6"
    )
    private Integer totalProyectos;

    @Schema(
            description = "Cantidad total de métricas registradas.",
            example = "4"
    )
    private Integer totalMetricas;

    @Schema(description = "Listado de usuarios enriquecidos.")
    private List<UserDashboardResponse> usuarios;

    @Schema(description = "Listado de proyectos.")
    private List<ProjectResponse> proyectos;

    @Schema(description = "Listado de métricas.")
    private List<MetricResponse> metricas;

}