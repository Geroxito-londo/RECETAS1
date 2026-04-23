package com.cesde.recetas.receta.controller;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.cesde.recetas.receta.dto.RecetaRequest;
import com.cesde.recetas.receta.dto.RecetaResponse;
import com.cesde.recetas.receta.exception.GlobalExceptionHandler;
import com.cesde.recetas.receta.model.Dificultad;
import com.cesde.recetas.receta.service.RecetaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

class RecetaControllerTest {

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Mock
    private RecetaService recetaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        RecetaController controller = new RecetaController(recetaService);
        LocalValidatorFactoryBean validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .setMessageConverters(new MappingJackson2HttpMessageConverter(objectMapper))
                .build();
    }

    @Test
    void shouldListRecipes() throws Exception {
        RecetaResponse response = new RecetaResponse(
                1L,
                "Hamburguesa doble carne",
                "Hamburguesa casera",
                List.of("Pan", "Carne"),
                List.of("Cocinar", "Armar"),
                35,
                2,
                "Comida rapida",
                Dificultad.MEDIA,
                true,
                LocalDateTime.of(2026, 4, 22, 10, 0),
                LocalDateTime.of(2026, 4, 22, 10, 0)
        );

        when(recetaService.listarRecetas()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/recetas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Hamburguesa doble carne"))
                .andExpect(jsonPath("$[0].dificultad").value("MEDIA"));
    }

    @Test
    void shouldFilterRecipesByCategory() throws Exception {
        RecetaResponse response = new RecetaResponse(
                2L,
                "Arepa con huevo",
                "Desayuno tradicional",
                List.of("Arepa", "Huevos"),
                List.of("Calentar", "Freir"),
                12,
                2,
                "Desayuno",
                Dificultad.FACIL,
                false,
                LocalDateTime.of(2026, 4, 22, 9, 0),
                LocalDateTime.of(2026, 4, 22, 9, 0)
        );

        when(recetaService.listarRecetasPorCategoria("Desayuno")).thenReturn(List.of(response));

        mockMvc.perform(get("/api/recetas/categoria/Desayuno"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].categoria").value("Desayuno"));
    }

    @Test
    void shouldCreateRecipe() throws Exception {
        RecetaRequest request = new RecetaRequest(
                "Pastas con queso",
                "Pasta rapida con queso",
                List.of("Pasta", "Queso"),
                List.of("Cocinar pasta", "Agregar queso"),
                25,
                3,
                "Almuerzo",
                Dificultad.FACIL,
                true
        );

        RecetaResponse response = new RecetaResponse(
                3L,
                request.nombre(),
                request.descripcion(),
                request.ingredientes(),
                request.pasos(),
                request.tiempoMinutos(),
                request.porciones(),
                request.categoria(),
                request.dificultad(),
                request.destacada(),
                LocalDateTime.of(2026, 4, 22, 11, 0),
                LocalDateTime.of(2026, 4, 22, 11, 0)
        );

        when(recetaService.crearReceta(request)).thenReturn(response);

        mockMvc.perform(post("/api/recetas")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/recetas/3"))
                .andExpect(jsonPath("$.nombre").value("Pastas con queso"))
                .andExpect(jsonPath("$.destacada").value(true));
    }

    @Test
    void shouldRejectInvalidRecipe() throws Exception {
        RecetaRequest request = new RecetaRequest(
                "",
                "",
                List.of(),
                List.of(),
                0,
                0,
                " ",
                null,
                null
        );

        mockMvc.perform(post("/api/recetas")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.nombre").exists())
                .andExpect(jsonPath("$.details.descripcion").exists())
                .andExpect(jsonPath("$.details.ingredientes").exists())
                .andExpect(jsonPath("$.details.pasos").exists())
                .andExpect(jsonPath("$.details.dificultad").exists());
    }

    @Test
    void shouldDeleteRecipe() throws Exception {
        doNothing().when(recetaService).eliminarReceta(5L);

        mockMvc.perform(delete("/api/recetas/5"))
                .andExpect(status().isNoContent());

        verify(recetaService).eliminarReceta(5L);
    }
}
