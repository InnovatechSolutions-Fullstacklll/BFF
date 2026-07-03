package com.Inovatech.bff_gateway.controller;

import com.Inovatech.bff_gateway.dto.response.AdminDashboardResponse;
import com.Inovatech.bff_gateway.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(
        name = "Administración",
        description = "Operaciones administrativas."
)
public class AdminController {

    private final AdminService adminService;

    @Operation(
            summary = "Obtiene el Dashboard Administrativo",
            description = "Devuelve estadísticas avanzadas para administradores"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dashboard administrativo generado correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno")
    })

    @GetMapping("/dashboard")
    public AdminDashboardResponse dashboard() {

        return adminService.getDashboard();

    }

}