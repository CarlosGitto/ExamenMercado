package org.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta con estadísticas de ADN analizados")
public class StatsResponse {

    @Schema(description = "Cantidad de ADN mutante", example = "40")
    private long countMutantDna;

    @Schema(description = "Cantidad de ADN humano", example = "100")
    private long countHumanDna;

    @Schema(description = "Relación mutant/human", example = "0.4")
    private double ratio;
}
