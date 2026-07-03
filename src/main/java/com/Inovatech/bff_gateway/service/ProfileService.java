package com.Inovatech.bff_gateway.service;

import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import com.Inovatech.bff_gateway.dto.response.ProfileResponse;
import com.Inovatech.bff_gateway.dto.response.UserDashboardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final AggregationService aggregationService;

    public ProfileResponse getProfile(String email){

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