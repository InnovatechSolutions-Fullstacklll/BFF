package com.Inovatech.bff_gateway.service;

import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import com.Inovatech.bff_gateway.dto.response.ProfileResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final AggregationService aggregationService;

    /**
     * Devuelve todos los usuarios enriquecidos con su rol.
     */
    public List<UserDashboardResponse> getUsers(){

        return aggregationService.getUsersWithRoles();

    }

    /**
     * Devuelve un usuario por email.
     */
    public UserDashboardResponse getUser(String email){

        return aggregationService.getUserByEmail(email);

    }

    /**
     * Devuelve el perfil completo del usuario.
     */
    public ProfileResponse getFullProfile(String email){

        UserDashboardResponse user =
                aggregationService.getUserByEmail(email);

        List<ProjectResponse> projects =
                aggregationService.getProjectsByUser(email);

        return ProfileResponse.builder()

                .id(user.getId())

                .nombre(user.getNombre())

                .email(user.getEmail())

                .role(user.getRole())

                .cantidadProyectos(projects.size())

                .proyectos(projects)

                .build();

    }

}