package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.dto.ApiError;
import org.example.dto.MutantRequest;
import org.example.dto.StatsResponse;
import org.example.service.MutantService;
import org.example.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@Tag(name = "Mutants", description = "Endpoints para detección de mutantes y estadísticas")
public class MutantController {

    private final MutantService mutantService;
    private final StatsService statsService;

    public MutantController(MutantService mutantService, StatsService statsService) {
        this.mutantService = mutantService;
        this.statsService = statsService;
    }

    @Operation(summary = "Verifica si el ADN pertenece a un mutante", responses = {
            @ApiResponse(responseCode = "200", description = "ADN mutante"),
            @ApiResponse(responseCode = "403", description = "ADN humano"),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida", content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/mutant")
    public ResponseEntity<Void> isMutant(@Valid @RequestBody MutantRequest request) {
        String[] dnaArray = request.getDna().toArray(String[]::new);
        boolean isMutant = mutantService.process(dnaArray);

        return isMutant
                ? ResponseEntity.ok().build()
                : ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    @Operation(summary = "Obtiene estadísticas de ADN analizados", responses = {
            @ApiResponse(responseCode = "200", description = "Estadísticas", content = @Content(schema = @Schema(implementation = StatsResponse.class)))
    })
    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> stats() {
        return ResponseEntity.ok(statsService.getStats());
    }
}
