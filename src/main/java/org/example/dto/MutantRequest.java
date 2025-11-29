package org.example.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.validation.ValidDna;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Solicitud para verificar si un ADN pertenece a un mutante")
public class MutantRequest {

    @Schema(description = "Matriz NxN de ADN compuesta por las letras A, T, C, G", example = "[\"ATGCGA\",\"CAGTGC\",\"TTATGT\",\"AGAAGG\",\"CCCCTA\",\"TCACTG\"]")
    @NotEmpty(message = "El campo dna no puede estar vacío")
    @Size(min = 4, message = "El ADN debe tener al menos 4 filas")
    @ValidDna
    private List<String> dna;
}
