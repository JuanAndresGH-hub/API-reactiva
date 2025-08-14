package com.tuorg.recetasapi.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("recetas")
public record Receta(
        @Id Long id,
        String nombre,
        String descripcion,
        @Column("tiempo_minutos") Integer tiempoMinutos,
        Dificultad dificultad,
        String ingredientes,
        String instrucciones,
        @Column("fecha_creacion") LocalDateTime fechaCreacion
) {
    public enum Dificultad { FACIL, MEDIA, DIFICIL }
}
