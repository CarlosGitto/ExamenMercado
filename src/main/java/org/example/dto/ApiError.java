package org.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Schema(description = "Estructura estándar de error de la API")
public class ApiError {

    @Schema(description = "Fecha y hora del error")
    private LocalDateTime timestamp;

    @Schema(description = "Código HTTP", example = "400")
    private int status;

    @Schema(description = "Error HTTP", example = "Bad Request")
    private String error;

    @Schema(description = "Mensaje principal del error", example = "Solicitud inválida")
    private String message;

    @Schema(description = "Path del endpoint", example = "/mutant")
    private String path;

    @Schema(description = "Listado de errores de validación")
    private List<String> validationErrors;
}
