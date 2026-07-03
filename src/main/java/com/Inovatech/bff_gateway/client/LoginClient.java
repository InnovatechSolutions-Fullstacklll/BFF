package com.Inovatech.bff_gateway.client;

import com.Inovatech.bff_gateway.dto.login.LoginRequest;
import com.Inovatech.bff_gateway.dto.login.LoginResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "login-service",
        url = "http://localhost:9092"
)
public interface LoginClient {

    @PostMapping("/api/login/auth")
    LoginResponse login(
            @RequestBody LoginRequest request
    );

}