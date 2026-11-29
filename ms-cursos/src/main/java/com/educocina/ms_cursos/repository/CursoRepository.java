package com.educocina.ms_cursos.repository;

import com.educocina.ms_cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByCategoriaIgnoreCase(String categoria);
    List<Curso> findByNivelIgnoreCase(String nivel);
}
