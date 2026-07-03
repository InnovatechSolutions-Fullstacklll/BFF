package com.Inovatech.bff_gateway.dto.statistics;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Distribución de usuarios según su rol.")
public class RoleStatistics {

    @Schema(example = "3")
    private int admins;

    @Schema(example = "2")
    private int masters;

    @Schema(example = "13")
    private int developers;

    @Schema(example = "18")
    private int totalUsuarios;

}