package com.Inovatech.bff_gateway.service;

import com.Inovatech.bff_gateway.client.MetricClient;
import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import com.Inovatech.bff_gateway.dto.response.AdminDashboardResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import com.Inovatech.bff_gateway.dto.statistics.ProjectStatistics;
import com.Inovatech.bff_gateway.dto.statistics.RoleStatistics;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final AggregationService aggregationService;

    //private final MetricClient metricClient;

    public AdminDashboardResponse getDashboard() {

        List<UserDashboardResponse> dashboardUsers =
                aggregationService.getUsersWithRoles();

        List<ProjectResponse> projects =
                aggregationService.getProjects();

        List<MetricResponse> metrics =
                aggregationService.getMetrics();

        RoleStatistics roleStatistics =
                aggregationService.getRoleStatistics();

        ProjectStatistics projectStatistics =
                aggregationService.getProjectStatistics();

        return AdminDashboardResponse.builder()

                .usuarios(dashboardUsers)

                .proyectos(projects)

                .metricas(metrics)

                .totalUsuarios(roleStatistics.getTotalUsuarios())

                .totalAdmins(roleStatistics.getAdmins())

                .totalMasters(roleStatistics.getMasters())

                .totalDevelopers(roleStatistics.getDevelopers())

                .totalProyectos(projectStatistics.getTotalProyectos())

                .proyectosActivos(projectStatistics.getProyectosActivos())

                .proyectosPendientes(projectStatistics.getProyectosPendientes())

                .proyectosFinalizados(projectStatistics.getProyectosFinalizados())

                .promedioIntegrantesPorProyecto(projectStatistics.getPromedioIntegrantes())

                .totalMetricas(metrics.size())

                .build();

    }

}