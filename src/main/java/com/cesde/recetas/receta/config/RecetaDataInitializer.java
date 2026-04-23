package com.cesde.recetas.receta.config;

import com.cesde.recetas.receta.model.Dificultad;
import com.cesde.recetas.receta.model.Receta;
import com.cesde.recetas.receta.repository.RecetaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RecetaDataInitializer implements CommandLineRunner {

    private final RecetaRepository recetaRepository;

    @Override
    public void run(String... args) {
        if (recetaRepository.count() > 0) {
            return;
        }

        recetaRepository.saveAll(List.of(
                crearReceta(
                        "Arroz con huevo y alinos",
                        "Receta sencilla para un desayuno rapido con arroz, huevo y alinos basicos.",
                        List.of("Arroz cocido", "Huevos", "Cebolla", "Tomate", "Sal"),
                        List.of("Picar la cebolla y el tomate.", "Hacer un guiso corto con los alinos.", "Freir los huevos.", "Servir el arroz con el guiso y los huevos encima."),
                        15,
                        2,
                        "Desayuno",
                        Dificultad.FACIL,
                        true
                ),
                crearReceta(
                        "Pastas con queso",
                        "Pasta cremosa y rapida con queso derretido para almuerzo o cena.",
                        List.of("Pasta", "Queso mozzarella", "Mantequilla", "Leche", "Sal"),
                        List.of("Cocinar la pasta.", "Derretir mantequilla con leche.", "Agregar el queso y mezclar.", "Unir la salsa con la pasta."),
                        25,
                        3,
                        "Almuerzo",
                        Dificultad.FACIL,
                        true
                ),
                crearReceta(
                        "Torta de pescado",
                        "Torta salada de pescado ideal para un almuerzo casero.",
                        List.of("Filete de pescado", "Papa cocida", "Huevos", "Pan rallado", "Cebolla"),
                        List.of("Cocinar y desmenuzar el pescado.", "Mezclar con papa, huevo y cebolla.", "Dar forma a la torta.", "Hornear hasta dorar."),
                        45,
                        4,
                        "Almuerzo",
                        Dificultad.MEDIA,
                        true
                ),
                crearReceta(
                        "Hamburguesa doble carne",
                        "Hamburguesa casera con doble porcion de carne y queso.",
                        List.of("Pan hamburguesa", "Carne molida", "Queso", "Lechuga", "Tomate"),
                        List.of("Formar dos carnes delgadas.", "Cocinar la carne en plancha.", "Armar la hamburguesa con pan, vegetales y queso.", "Servir caliente."),
                        35,
                        2,
                        "Comida rapida",
                        Dificultad.MEDIA,
                        true
                ),
                crearReceta(
                        "Salchipapas mixta",
                        "Plato rapido con papas fritas, salchicha y salsa.",
                        List.of("Papas", "Salchichas", "Queso rallado", "Salsa de tomate", "Mayonesa"),
                        List.of("Cortar y freir las papas.", "Cocinar las salchichas.", "Mezclar todo en una bandeja.", "Agregar salsas y queso al final."),
                        20,
                        2,
                        "Comida rapida",
                        Dificultad.FACIL,
                        true
                ),
                crearReceta(
                        "Arepa con huevo",
                        "Desayuno tradicional con arepa caliente y huevo frito.",
                        List.of("Arepas", "Huevos", "Aceite", "Sal"),
                        List.of("Calentar las arepas.", "Freir los huevos.", "Servir la arepa con el huevo encima."),
                        12,
                        2,
                        "Desayuno",
                        Dificultad.FACIL,
                        false
                ),
                crearReceta(
                        "Omelette de jamon y queso",
                        "Opcion ligera y rapida para desayuno.",
                        List.of("Huevos", "Jamon", "Queso", "Mantequilla", "Sal"),
                        List.of("Batir los huevos.", "Agregar jamon y queso.", "Cocinar en sarten con mantequilla.", "Doblar y servir."),
                        10,
                        1,
                        "Desayuno",
                        Dificultad.FACIL,
                        false
                ),
                crearReceta(
                        "Pollo guisado con arroz",
                        "Almuerzo completo con pollo sazonado y arroz blanco.",
                        List.of("Pollo", "Arroz", "Cebolla", "Tomate", "Ajo"),
                        List.of("Preparar el guiso con cebolla, tomate y ajo.", "Agregar el pollo y cocinar.", "Acompanarlo con arroz blanco."),
                        50,
                        4,
                        "Almuerzo",
                        Dificultad.MEDIA,
                        false
                ),
                crearReceta(
                        "Sandwich de pollo",
                        "Receta practica para una comida rapida o cena ligera.",
                        List.of("Pan tajado", "Pollo desmechado", "Queso", "Lechuga", "Mayonesa"),
                        List.of("Tostar el pan.", "Mezclar el pollo con mayonesa.", "Armar el sandwich con queso y lechuga."),
                        15,
                        2,
                        "Comida rapida",
                        Dificultad.FACIL,
                        false
                ),
                crearReceta(
                        "Ensalada de atun",
                        "Cena fresca con vegetales y atun.",
                        List.of("Atun", "Lechuga", "Tomate", "Maiz", "Limon"),
                        List.of("Picar los vegetales.", "Agregar el atun y el maiz.", "Condimentar con limon y sal."),
                        10,
                        2,
                        "Cena",
                        Dificultad.FACIL,
                        false
                ),
                crearReceta(
                        "Sopa de verduras",
                        "Sopa casera y nutritiva para almuerzo o cena.",
                        List.of("Zanahoria", "Papa", "Apio", "Cebolla", "Caldo"),
                        List.of("Picar las verduras.", "Llevar al caldo caliente.", "Cocinar hasta que esten blandas.", "Servir caliente."),
                        30,
                        4,
                        "Cena",
                        Dificultad.MEDIA,
                        false
                ),
                crearReceta(
                        "Empanadas caseras",
                        "Empanadas doradas rellenas de carne y papa.",
                        List.of("Masa para empanadas", "Carne molida", "Papa", "Cebolla", "Aceite"),
                        List.of("Preparar el relleno.", "Rellenar la masa.", "Cerrar bien las empanadas.", "Freir hasta dorar."),
                        40,
                        6,
                        "Comida rapida",
                        Dificultad.MEDIA,
                        true
                )
        ));
    }

    private Receta crearReceta(
            String nombre,
            String descripcion,
            List<String> ingredientes,
            List<String> pasos,
            Integer tiempoMinutos,
            Integer porciones,
            String categoria,
            Dificultad dificultad,
            Boolean destacada
    ) {
        return Receta.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .ingredientes(ingredientes)
                .pasos(pasos)
                .tiempoMinutos(tiempoMinutos)
                .porciones(porciones)
                .categoria(categoria)
                .dificultad(dificultad)
                .destacada(destacada)
                .build();
    }
}
