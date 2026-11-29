package com.educocina.ms_productos.repository;

import com.educocina.ms_productos.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findAllByOrderByEsMasterMartiniDescNombreAsc();
    List<Producto> findByCursoIdOrderByEsMasterMartiniDescNombreAsc(Long cursoId);
    List<Producto> findByCategoriaIgnoreCaseOrderByEsMasterMartiniDescNombreAsc(String categoria);
    List<Producto> findByEsMasterMartiniTrueOrderByNombreAsc();
}