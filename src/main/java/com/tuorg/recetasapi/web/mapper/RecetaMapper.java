package com.tuorg.recetasapi.web.mapper;

import com.tuorg.recetasapi.domain.model.Receta;
import com.tuorg.recetasapi.web.dto.RecetaCreateDTO;
import com.tuorg.recetasapi.web.dto.RecetaUpdateDTO;

import java.time.LocalDateTime;

public final class RecetaMapper {
    private RecetaMapper() {}

    public static Receta fromCreate(Long id, RecetaCreateDTO dto) {
        return new Receta(
                id,
                dto.nombre(),
                dto.descripcion(),
                dto.tiempoMinutos(),
                dto.dificultad(),
                dto.ingredientes(),
                dto.instrucciones(),
                LocalDateTime.now() // fecha_creacion
        );
    }

    public static Receta fromUpdate(Long id, Receta old, RecetaUpdateDTO dto) {
        return new Receta(
                id,
                dto.nombre(),
                dto.descripcion(),
                dto.tiempoMinutos(),
                dto.dificultad(),
                dto.ingredientes(),
                dto.instrucciones(),
                old.fechaCreacion() != null ? old.fechaCreacion() : LocalDateTime.now()
        );
    }
}
