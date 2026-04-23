package com.cesde.recetas.receta.dto;

import com.cesde.recetas.receta.model.Dificultad;
import java.time.LocalDateTime;
import java.util.List;

public record RecetaResponse(
        Long id,
        String nombre,
        String descripcion,
        List<String> ingredientes,
        List<String> pasos,
        Integer tiempoMinutos,
        Integer porciones,
        String categoria,
        Dificultad dificultad,
        Boolean destacada,
        LocalDateTime fechaCreacion,
        LocalDateTime fechaActualizacion
) {
}
