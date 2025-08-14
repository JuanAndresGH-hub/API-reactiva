package com.tuorg.recetasapi.web.dto;

import com.tuorg.recetasapi.domain.model.Receta.Dificultad;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RecetaUpdateDTO(
        @NotBlank String nombre,
        String descripcion,
        @NotNull @Min(1) Integer tiempoMinutos,
        @NotNull Dificultad dificultad,
        String ingredientes,
        String instrucciones
) {}
