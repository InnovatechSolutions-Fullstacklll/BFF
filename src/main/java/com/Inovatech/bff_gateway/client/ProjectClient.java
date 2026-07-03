package com.Inovatech.bff_gateway.client;

import com.Inovatech.bff_gateway.dto.project.ProjectResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "projects-service",
        url = "http://localhost:9094"
)
public interface ProjectClient {

    @GetMapping("/api/projects")
    List<ProjectResponse> getProjects();

}