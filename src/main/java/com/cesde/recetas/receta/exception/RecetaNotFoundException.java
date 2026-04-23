package com.cesde.recetas.receta.exception;

public class RecetaNotFoundException extends RuntimeException {

    public RecetaNotFoundException(Long id) {
        super("No se encontro la receta con id " + id);
    }
}
