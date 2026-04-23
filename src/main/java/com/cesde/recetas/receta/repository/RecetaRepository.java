package com.cesde.recetas.receta.repository;

import com.cesde.recetas.receta.model.Dificultad;
import com.cesde.recetas.receta.model.Receta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

    List<Receta> findAllByOrderByNombreAsc();

    List<Receta> findByCategoriaIgnoreCaseOrderByNombreAsc(String categoria);

    List<Receta> findByDificultadOrderByNombreAsc(Dificultad dificultad);

    List<Receta> findByTiempoMinutosLessThanEqualOrderByTiempoMinutosAscNombreAsc(Integer tiempoMinutos);

    List<Receta> findByPorcionesGreaterThanEqualOrderByPorcionesAscNombreAsc(Integer porciones);

    List<Receta> findByNombreContainingIgnoreCaseOrderByNombreAsc(String nombre);

    List<Receta> findByDestacadaTrueOrderByNombreAsc();

    @Query("select distinct r.categoria from Receta r where r.categoria is not null order by r.categoria asc")
    List<String> findCategoriasDisponibles();

    @Query("""
            select distinct r
            from Receta r
            join r.ingredientes ingrediente
            where lower(ingrediente) like lower(concat('%', :ingrediente, '%'))
            order by r.nombre asc
            """)
    List<Receta> buscarPorIngrediente(@Param("ingrediente") String ingrediente);
}
