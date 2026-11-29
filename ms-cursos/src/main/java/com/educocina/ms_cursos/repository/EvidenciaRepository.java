package com.educocina.ms_cursos.repository;

import com.educocina.ms_cursos.model.Evidencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvidenciaRepository extends JpaRepository<Evidencia, Long> {
    List<Evidencia> findByCursoIdOrderByFechaSubidaDesc(Long cursoId);
    List<Evidencia> findByUsuarioIdOrderByFechaSubidaDesc(Long usuarioId);
    List<Evidencia> findByPublicaEnGaleriaTrueOrderByFechaSubidaDesc();
    void deleteByCursoId(Long cursoId);
}