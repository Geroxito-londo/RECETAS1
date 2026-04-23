# Backend de recetas

Este proyecto quedo organizado en microservicios sencillos:

- `discovery-server`: registro Eureka en el puerto `8761`
- `api-gateway`: punto de entrada para el frontend en el puerto `8080`
- `recetas-service`: microservicio de recetas en el puerto `8081`

## Orden para levantar

1. Levantar `discovery-server`
2. Levantar `recetas-service`
3. Levantar `api-gateway`

## Comandos

Desde la carpeta raiz puedes usar el wrapper de Gradle:

```powershell
.\gradlew.bat -p discovery-server bootRun
.\gradlew.bat bootRun
.\gradlew.bat -p api-gateway bootRun
```

## Punto de entrada para frontend

El frontend debe consumir el gateway:

- Base URL: `http://localhost:8080`

## Endpoints GET listos

1. `GET /api/recetas`
2. `GET /api/recetas/{id}`
3. `GET /api/recetas/categorias`
4. `GET /api/recetas/categoria/{categoria}`
5. `GET /api/recetas/dificultad/{dificultad}`
6. `GET /api/recetas/ingrediente/{ingrediente}`
7. `GET /api/recetas/tiempo/max/{tiempoMaximo}`
8. `GET /api/recetas/porciones/min/{porcionesMinimas}`
9. `GET /api/recetas/buscar?nombre=texto`
10. `GET /api/recetas/destacadas`
11. `GET /api/recetas/rapidas`

## CRUD basico

- `POST /api/recetas`
- `PUT /api/recetas/{id}`
- `DELETE /api/recetas/{id}`

## Datos iniciales

El servicio arranca con recetas de ejemplo como:

- Arroz con huevo y alinos
- Pastas con queso
- Torta de pescado
- Hamburguesa doble carne
- Salchipapas mixta
- Arepa con huevo
- Omelette de jamon y queso
- Pollo guisado con arroz
- Sandwich de pollo
- Ensalada de atun
- Sopa de verduras
- Empanadas caseras
