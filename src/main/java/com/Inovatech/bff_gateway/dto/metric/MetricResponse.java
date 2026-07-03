package com.Inovatech.bff_gateway.dto.metric;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "Métricas generales del sistema.")
public class MetricResponse {

    @Schema(example = "1")
    private Long id;

    @Schema(example = "18")
    private Integer logrosCompletados;

    @Schema(example = "6")
    private Integer objetivosActivos;

    @Schema(example = "84")
    private Integer avancePromedio;

    @Schema(example = "2")
    private Integer pendientesCriticos;

    @Schema(description = "Objetivos actualmente definidos.")
    private List<String> objetivosPlanteados;

    @Schema(description = "Últimos logros obtenidos.")
    private List<String> logrosRecientes;

    @Schema(description = "Logros mensuales.")
    private List<Integer> logrosMensuales;

    @Schema(description = "Objetivos mensuales.")
    private List<Integer> objetivosMensuales;

}