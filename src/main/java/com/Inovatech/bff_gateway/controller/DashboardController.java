package com.Inovatech.bff_gateway.controller;

import com.Inovatech.bff_gateway.dto.response.DashboardResponse;
import com.Inovatech.bff_gateway.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor

@Tag(
        name = "Dashboard",
        description = "Endpoints que consolidan información proveniente de múltiples microservicios."
)
public class DashboardController {

    private final DashboardService dashboardService;

    @Operation(

            summary = "Obtiene el Dashboard",

            description = """
                Consulta simultáneamente los microservicios de:

                - Register
                - Roles
                - Projects
                - Metrics

                y retorna una vista consolidada para el Frontend.
                """

    )

    @ApiResponses({

            @ApiResponse(responseCode = "200", description = "Dashboard generado correctamente"),

            @ApiResponse(responseCode = "500", description = "Error interno")

    })

    @GetMapping
    public DashboardResponse dashboard(){

        return dashboardService.getDashboard();

    }

}