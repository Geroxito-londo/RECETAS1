package com.cesde.recetas.receta.service;

import com.cesde.recetas.receta.dto.RecetaRequest;
import com.cesde.recetas.receta.dto.RecetaResponse;
import com.cesde.recetas.receta.exception.RecetaNotFoundException;
import com.cesde.recetas.receta.model.Dificultad;
import com.cesde.recetas.receta.model.Receta;
import com.cesde.recetas.receta.repository.RecetaRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RecetaService {

    private final RecetaRepository recetaRepository;

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetas() {
        return toResponseList(recetaRepository.findAllByOrderByNombreAsc());
    }

    @Transactional(readOnly = true)
    public RecetaResponse obtenerReceta(Long id) {
        return toResponse(buscarReceta(id));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetasPorCategoria(String categoria) {
        return toResponseList(recetaRepository.findByCategoriaIgnoreCaseOrderByNombreAsc(categoria));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetasPorDificultad(String dificultad) {
        Dificultad dificultadNormalizada = Dificultad.valueOf(dificultad.trim().toUpperCase(Locale.ROOT));
        return toResponseList(recetaRepository.findByDificultadOrderByNombreAsc(dificultadNormalizada));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetasPorIngrediente(String ingrediente) {
        return toResponseList(recetaRepository.buscarPorIngrediente(ingrediente));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetasPorTiempoMaximo(Integer tiempoMaximo) {
        return toResponseList(recetaRepository.findByTiempoMinutosLessThanEqualOrderByTiempoMinutosAscNombreAsc(tiempoMaximo));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRecetasPorPorcionesMinimas(Integer porcionesMinimas) {
        return toResponseList(recetaRepository.findByPorcionesGreaterThanEqualOrderByPorcionesAscNombreAsc(porcionesMinimas));
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> buscarRecetasPorNombre(String nombre) {
        return toResponseList(recetaRepository.findByNombreContainingIgnoreCaseOrderByNombreAsc(nombre));
    }

    @Transactional(readOnly = true)
    public List<String> listarCategorias() {
        return recetaRepository.findCategoriasDisponibles();
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarDestacadas() {
        return toResponseList(recetaRepository.findByDestacadaTrueOrderByNombreAsc());
    }

    @Transactional(readOnly = true)
    public List<RecetaResponse> listarRapidas() {
        return recetaRepository.findByTiempoMinutosLessThanEqualOrderByTiempoMinutosAscNombreAsc(20)
                .stream()
                .limit(5)
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public RecetaResponse crearReceta(RecetaRequest request) {
        return toResponse(recetaRepository.save(toReceta(request)));
    }

    @Transactional
    public RecetaResponse actualizarReceta(Long id, RecetaRequest request) {
        Receta receta = buscarReceta(id);
        receta.setNombre(request.nombre().trim());
        receta.setDescripcion(request.descripcion().trim());
        receta.setIngredientes(normalizarLista(request.ingredientes()));
        receta.setPasos(normalizarLista(request.pasos()));
        receta.setTiempoMinutos(request.tiempoMinutos());
        receta.setPorciones(request.porciones());
        receta.setCategoria(normalizarCategoria(request.categoria()));
        receta.setDificultad(request.dificultad());
        receta.setDestacada(normalizarDestacada(request.destacada()));
        return toResponse(recetaRepository.save(receta));
    }

    @Transactional
    public void eliminarReceta(Long id) {
        recetaRepository.delete(buscarReceta(id));
    }

    private Receta buscarReceta(Long id) {
        return recetaRepository.findById(id)
                .orElseThrow(() -> new RecetaNotFoundException(id));
    }

    private Receta toReceta(RecetaRequest request) {
        return Receta.builder()
                .nombre(request.nombre().trim())
                .descripcion(request.descripcion().trim())
                .ingredientes(normalizarLista(request.ingredientes()))
                .pasos(normalizarLista(request.pasos()))
                .tiempoMinutos(request.tiempoMinutos())
                .porciones(request.porciones())
                .categoria(normalizarCategoria(request.categoria()))
                .dificultad(request.dificultad())
                .destacada(normalizarDestacada(request.destacada()))
                .build();
    }

    private List<RecetaResponse> toResponseList(List<Receta> recetas) {
        return recetas.stream()
                .map(this::toResponse)
                .toList();
    }

    private RecetaResponse toResponse(Receta receta) {
        return new RecetaResponse(
                receta.getId(),
                receta.getNombre(),
                receta.getDescripcion(),
                List.copyOf(receta.getIngredientes()),
                List.copyOf(receta.getPasos()),
                receta.getTiempoMinutos(),
                receta.getPorciones(),
                receta.getCategoria(),
                receta.getDificultad(),
                receta.getDestacada(),
                receta.getFechaCreacion(),
                receta.getFechaActualizacion()
        );
    }

    private ArrayList<String> normalizarLista(List<String> valores) {
        return valores.stream()
                .map(String::trim)
                .filter(valor -> !valor.isBlank())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private String normalizarCategoria(String categoria) {
        return categoria == null || categoria.isBlank() ? null : categoria.trim();
    }

    private Boolean normalizarDestacada(Boolean destacada) {
        return destacada != null && destacada;
    }
}
