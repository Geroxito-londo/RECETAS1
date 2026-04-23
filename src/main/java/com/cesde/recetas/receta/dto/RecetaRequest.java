package com.cesde.recetas.receta.dto;

import com.cesde.recetas.receta.model.Dificultad;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record RecetaRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 120, message = "El nombre no puede superar los 120 caracteres")
        String nombre,

        @NotBlank(message = "La descripcion es obligatoria")
        String descripcion,

        @NotEmpty(message = "Debes registrar al menos un ingrediente")
        List<@NotBlank(message = "Cada ingrediente debe tener contenido") String> ingredientes,

        @NotEmpty(message = "Debes registrar al menos un paso")
        List<@NotBlank(message = "Cada paso debe tener contenido") String> pasos,

        @NotNull(message = "El tiempo en minutos es obligatorio")
        @Min(value = 1, message = "El tiempo en minutos debe ser mayor que cero")
        Integer tiempoMinutos,

        @NotNull(message = "Las porciones son obligatorias")
        @Min(value = 1, message = "Las porciones deben ser mayores que cero")
        Integer porciones,

        @Size(max = 80, message = "La categoria no puede superar los 80 caracteres")
        String categoria,

        @NotNull(message = "La dificultad es obligatoria")
        Dificultad dificultad,

        Boolean destacada
) {
}
