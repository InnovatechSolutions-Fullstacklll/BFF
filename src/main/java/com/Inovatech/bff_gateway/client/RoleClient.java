package com.Inovatech.bff_gateway.client;

import com.Inovatech.bff_gateway.dto.role.RoleResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "roles-service",
        url = "http://localhost:9093"
)
public interface RoleClient {

    @GetMapping("/api/roles")
    List<RoleResponse> getRoles();

}