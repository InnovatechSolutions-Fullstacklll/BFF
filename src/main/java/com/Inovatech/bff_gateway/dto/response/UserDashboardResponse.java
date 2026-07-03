package com.Inovatech.bff_gateway.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Usuario enriquecido con la información de su rol.")
public class UserDashboardResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "Camilo")
    private String nombre;

    @Schema(example = "camilo@test.com")
    private String email;

    @Schema(example = "ADMIN")
    private String role;

}