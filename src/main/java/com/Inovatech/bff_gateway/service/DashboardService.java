package com.Inovatech.bff_gateway.service;

import com.Inovatech.bff_gateway.client.MetricClient;
import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import com.Inovatech.bff_gateway.dto.response.DashboardResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final AggregationService aggregationService;

    //private final MetricClient metricClient;

    public DashboardResponse getDashboard() {

        List<UserDashboardResponse> users =
                aggregationService.getUsersWithRoles();

        List<ProjectResponse> projects =
                aggregationService.getProjects();

        List<MetricResponse> metrics =
                aggregationService.getMetrics();

        int admins = (int) users.stream()

                .filter(u -> u.getRole().equalsIgnoreCase("ADMIN"))

                .count();

        int masters = (int) users.stream()

                .filter(u -> u.getRole().equalsIgnoreCase("MASTER"))

                .count();

        int developers = (int) users.stream()

                .filter(u -> u.getRole().equalsIgnoreCase("DEVELOPER"))

                .count();

        return DashboardResponse.builder()

                .usuarios(users)

                .proyectos(projects)

                .metricas(metrics)

                .totalUsuarios(users.size())

                .totalAdmins(admins)

                .totalMasters(masters)

                .totalDevelopers(developers)

                .totalProyectos(projects.size())

                .totalMetricas(metrics.size())

                .build();

    }

}