package com.cesde.recetas.receta.controller;

import com.cesde.recetas.receta.dto.RecetaRequest;
import com.cesde.recetas.receta.dto.RecetaResponse;
import com.cesde.recetas.receta.service.RecetaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recetas")
@RequiredArgsConstructor
@Validated
public class RecetaController {

    private final RecetaService recetaService;

    @GetMapping
    public List<RecetaResponse> listarRecetas() {
        return recetaService.listarRecetas();
    }

    @GetMapping("/categorias")
    public List<String> listarCategorias() {
        return recetaService.listarCategorias();
    }

    @GetMapping("/categoria/{categoria}")
    public List<RecetaResponse> listarPorCategoria(@PathVariable String categoria) {
        return recetaService.listarRecetasPorCategoria(categoria);
    }

    @GetMapping("/dificultad/{dificultad}")
    public List<RecetaResponse> listarPorDificultad(@PathVariable String dificultad) {
        return recetaService.listarRecetasPorDificultad(dificultad);
    }

    @GetMapping("/ingrediente/{ingrediente}")
    public List<RecetaResponse> listarPorIngrediente(@PathVariable String ingrediente) {
        return recetaService.listarRecetasPorIngrediente(ingrediente);
    }

    @GetMapping("/tiempo/max/{tiempoMaximo}")
    public List<RecetaResponse> listarPorTiempoMaximo(@PathVariable @Min(1) Integer tiempoMaximo) {
        return recetaService.listarRecetasPorTiempoMaximo(tiempoMaximo);
    }

    @GetMapping("/porciones/min/{porcionesMinimas}")
    public List<RecetaResponse> listarPorPorcionesMinimas(@PathVariable @Min(1) Integer porcionesMinimas) {
        return recetaService.listarRecetasPorPorcionesMinimas(porcionesMinimas);
    }

    @GetMapping("/buscar")
    public List<RecetaResponse> buscarPorNombre(@RequestParam @NotBlank String nombre) {
        return recetaService.buscarRecetasPorNombre(nombre);
    }

    @GetMapping("/destacadas")
    public List<RecetaResponse> listarDestacadas() {
        return recetaService.listarDestacadas();
    }

    @GetMapping("/rapidas")
    public List<RecetaResponse> listarRapidas() {
        return recetaService.listarRapidas();
    }

    @GetMapping("/{id}")
    public RecetaResponse obtenerReceta(@PathVariable Long id) {
        return recetaService.obtenerReceta(id);
    }

    @PostMapping
    public ResponseEntity<RecetaResponse> crearReceta(@Valid @RequestBody RecetaRequest request) {
        RecetaResponse creada = recetaService.crearReceta(request);
        return ResponseEntity.created(URI.create("/api/recetas/" + creada.id())).body(creada);
    }

    @PutMapping("/{id}")
    public RecetaResponse actualizarReceta(@PathVariable Long id, @Valid @RequestBody RecetaRequest request) {
        return recetaService.actualizarReceta(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarReceta(@PathVariable Long id) {
        recetaService.eliminarReceta(id);
        return ResponseEntity.noContent().build();
    }
}
