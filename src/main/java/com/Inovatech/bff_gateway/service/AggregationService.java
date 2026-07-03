package com.Inovatech.bff_gateway.service;

import com.Inovatech.bff_gateway.client.MetricClient;
import com.Inovatech.bff_gateway.client.ProjectClient;
import com.Inovatech.bff_gateway.client.RegisterClient;
import com.Inovatech.bff_gateway.client.RoleClient;
import com.Inovatech.bff_gateway.dto.metric.MetricResponse;
import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import com.Inovatech.bff_gateway.dto.register.UserResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import com.Inovatech.bff_gateway.dto.role.RoleResponse;
import com.Inovatech.bff_gateway.dto.statistics.ProjectStatistics;
import com.Inovatech.bff_gateway.dto.statistics.RoleStatistics;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AggregationService {

    private final RegisterClient registerClient;
    private final RoleClient roleClient;
    private final ProjectClient projectClient;
    private final MetricClient metricClient;

    /**
     * Obtiene todos los usuarios desde Register.
     */
    @CircuitBreaker(
            name = "registerService",
            fallbackMethod = "fallbackRegister"
    )
    @Cacheable("usersRaw")
    public List<UserResponse> getUsers() {
        return registerClient.getUsers();
    }

    public List<UserResponse> fallbackRegister(Exception ex) {
        return List.of();
    }

    /**
     * Obtiene todos los roles desde Roles.
     */
    @CircuitBreaker(
            name = "rolesService",
            fallbackMethod = "fallbackRoles"
    )
    @Cacheable("roles")
    public List<RoleResponse> getRoles() {
        return roleClient.getRoles();
    }

    public List<RoleResponse> fallbackRoles(Exception ex) {
        return List.of();
    }

    /**
     * Obtiene todos los proyectos.
     */
    @CircuitBreaker(
            name = "projectsService",
            fallbackMethod = "fallbackProjects"
    )
    @Cacheable("projects")
    public List<ProjectResponse> getProjects() {
        return projectClient.getProjects();
    }

    public List<ProjectResponse> fallbackProjects(Exception ex) {
        return List.of();
    }

    /**
     * Obtiene todas las métricas.
     */
    @CircuitBreaker(
            name = "metricsService",
            fallbackMethod = "fallbackMetrics"
    )
    @Cacheable("metrics")
    public List<MetricResponse> getMetrics() {
        return metricClient.getMetrics();
    }

    public List<MetricResponse> fallbackMetrics(Exception ex) {
        return List.of();
    }

    /**
     * Obtiene todos los usuarios enriquecidos con su rol.
     */
    @Cacheable("users")
    public List<UserDashboardResponse> getUsersWithRoles() {

        List<UserResponse> users = getUsers();
        List<RoleResponse> roles = getRoles();

        return users.stream()
                .map(user -> {

                    String role = roles.stream()
                            .filter(r -> r.getEmail().equalsIgnoreCase(user.getEmail()))
                            .map(RoleResponse::getRole)
                            .findFirst()
                            .orElse("DEVELOPER");

                    return UserDashboardResponse.builder()
                            .id(user.getId())
                            .nombre(user.getNombre())
                            .email(user.getEmail())
                            .role(role)
                            .build();

                })
                .toList();

    }

    public RoleStatistics getRoleStatistics() {

        List<UserDashboardResponse> users = getUsersWithRoles();

        int admins = (int) users.stream()
                .filter(u -> u.getRole().equalsIgnoreCase("ADMIN"))
                .count();

        int masters = (int) users.stream()
                .filter(u -> u.getRole().equalsIgnoreCase("MASTER"))
                .count();

        int developers = (int) users.stream()
                .filter(u -> u.getRole().equalsIgnoreCase("DEVELOPER"))
                .count();

        return RoleStatistics.builder()
                .admins(admins)
                .masters(masters)
                .developers(developers)
                .totalUsuarios(users.size())
                .build();

    }

    public ProjectStatistics getProjectStatistics() {

        List<ProjectResponse> projects = getProjects();

        int activos = (int) projects.stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("Activo"))
                .count();

        int pendientes = (int) projects.stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("Pendiente"))
                .count();

        int finalizados = (int) projects.stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("Finalizado"))
                .count();

        double promedio = projects.stream()
                .mapToInt(p -> p.getIntegrantes().size())
                .average()
                .orElse(0);

        return ProjectStatistics.builder()
                .totalProyectos(projects.size())
                .proyectosActivos(activos)
                .proyectosPendientes(pendientes)
                .proyectosFinalizados(finalizados)
                .promedioIntegrantes(promedio)
                .build();

    }

    public UserDashboardResponse getUserByEmail(String email) {

        return getUsersWithRoles()
                .stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    }

    public List<ProjectResponse> getProjectsByUser(String email) {

        return getProjects()
                .stream()
                .filter(project ->
                        project.getIntegrantes()
                                .stream()
                                .anyMatch(i -> i.equalsIgnoreCase(email))
                )
                .toList();

    }

}