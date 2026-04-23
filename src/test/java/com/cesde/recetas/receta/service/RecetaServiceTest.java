package com.cesde.recetas.receta.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.cesde.recetas.receta.dto.RecetaRequest;
import com.cesde.recetas.receta.exception.RecetaNotFoundException;
import com.cesde.recetas.receta.model.Dificultad;
import com.cesde.recetas.receta.model.Receta;
import com.cesde.recetas.receta.repository.RecetaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RecetaServiceTest {

    @Mock
    private RecetaRepository recetaRepository;

    @InjectMocks
    private RecetaService recetaService;

    private Receta receta;

    @BeforeEach
    void setUp() {
        receta = Receta.builder()
                .id(1L)
                .nombre("Bandeja Paisa")
                .descripcion("Plato tradicional")
                .ingredientes(List.of("Frijoles", "Arroz"))
                .pasos(List.of("Preparar frijoles", "Servir"))
                .tiempoMinutos(120)
                .porciones(4)
                .categoria("Almuerzo")
                .dificultad(Dificultad.MEDIA)
                .destacada(true)
                .fechaCreacion(LocalDateTime.of(2026, 4, 22, 9, 0))
                .fechaActualizacion(LocalDateTime.of(2026, 4, 22, 9, 0))
                .build();
    }

    @Test
    void shouldListRecipesOrderedByName() {
        when(recetaRepository.findAllByOrderByNombreAsc()).thenReturn(List.of(receta));

        var response = recetaService.listarRecetas();

        assertEquals(1, response.size());
        assertEquals("Bandeja Paisa", response.get(0).nombre());
        assertEquals(Dificultad.MEDIA, response.get(0).dificultad());
    }

    @Test
    void shouldCreateRecipeNormalizingData() {
        RecetaRequest request = new RecetaRequest(
                "Empanadas",
                "Masa rellena",
                List.of(" Harina ", " Carne "),
                List.of(" Preparar masa ", " Freir "),
                45,
                6,
                "  Fritos  ",
                Dificultad.FACIL,
                true
        );

        when(recetaRepository.save(any(Receta.class))).thenAnswer(invocation -> {
            Receta saved = invocation.getArgument(0);
            saved.setId(10L);
            saved.setFechaCreacion(LocalDateTime.of(2026, 4, 22, 12, 0));
            saved.setFechaActualizacion(LocalDateTime.of(2026, 4, 22, 12, 0));
            return saved;
        });

        var response = recetaService.crearReceta(request);

        assertEquals("Fritos", response.categoria());
        assertEquals("Empanadas", response.nombre());
        assertTrue(response.destacada());
        assertEquals("Harina", response.ingredientes().get(0));
    }

    @Test
    void shouldFilterByDifficultyIgnoringCase() {
        when(recetaRepository.findByDificultadOrderByNombreAsc(Dificultad.FACIL)).thenReturn(List.of(receta));

        var response = recetaService.listarRecetasPorDificultad("facil");

        assertEquals(1, response.size());
        verify(recetaRepository).findByDificultadOrderByNombreAsc(Dificultad.FACIL);
    }

    @Test
    void shouldUpdateRecipe() {
        RecetaRequest request = new RecetaRequest(
                "Bandeja Especial",
                "Version actualizada",
                List.of("Frijoles", "Arroz", "Carne"),
                List.of("Preparar", "Servir"),
                130,
                5,
                null,
                Dificultad.ALTA,
                false
        );

        when(recetaRepository.findById(1L)).thenReturn(Optional.of(receta));
        when(recetaRepository.save(any(Receta.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var response = recetaService.actualizarReceta(1L, request);

        assertEquals("Bandeja Especial", response.nombre());
        assertEquals(Dificultad.ALTA, response.dificultad());
        assertFalse(response.destacada());
        verify(recetaRepository).save(receta);
    }

    @Test
    void shouldThrowWhenRecipeDoesNotExist() {
        when(recetaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecetaNotFoundException.class, () -> recetaService.obtenerReceta(99L));
    }
}
