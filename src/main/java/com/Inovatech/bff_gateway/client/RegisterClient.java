package com.Inovatech.bff_gateway.client;

import com.Inovatech.bff_gateway.dto.register.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(
        name = "register-service",
        url = "http://localhost:9091"
)
public interface RegisterClient {

    @GetMapping("/api/register/user")
    List<UserResponse> getUsers();

}