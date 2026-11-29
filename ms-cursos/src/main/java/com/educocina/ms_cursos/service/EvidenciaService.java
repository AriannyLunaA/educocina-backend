package com.educocina.ms_cursos.service;

import com.educocina.ms_cursos.client.UsuarioClient;
import com.educocina.ms_cursos.dto.EvidenciaRequest;
import com.educocina.ms_cursos.dto.EvidenciaResponse;
import com.educocina.ms_cursos.dto.UsuarioExternoDto;
import com.educocina.ms_cursos.dto.VisibilidadGaleriaRequest;
import com.educocina.ms_cursos.model.Curso;
import com.educocina.ms_cursos.model.Evidencia;
import com.educocina.ms_cursos.repository.CursoRepository;
import com.educocina.ms_cursos.repository.EvidenciaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EvidenciaService {

    private final EvidenciaRepository evidenciaRepository;
    private final CursoRepository cursoRepository;
    private final UsuarioClient usuarioClient;

    public EvidenciaService(EvidenciaRepository evidenciaRepository,
                            CursoRepository cursoRepository,
                            UsuarioClient usuarioClient) {
        this.evidenciaRepository = evidenciaRepository;
        this.cursoRepository = cursoRepository;
        this.usuarioClient = usuarioClient;
    }

    private void validarPropietarioOAdmin(Evidencia evidencia, UsuarioExternoDto solicitante) {
        if (!solicitante.isAdmin() && !evidencia.getUsuarioId().equals(solicitante.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Acceso denegado: solo el estudiante dueno de la evidencia o un administrador puede modificarla"
            );
        }
    }

    @Transactional
    public EvidenciaResponse subirEvidencia(EvidenciaRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);

        Curso curso = cursoRepository.findById(request.getCursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        boolean publicar = Boolean.TRUE.equals(request.getPublicaEnGaleria());

        Evidencia nueva = new Evidencia(
                curso,
                solicitante.getId(),
                solicitante.getNombre(),
                request.getImagenUrl().trim(),
                request.getComentario() != null ? request.getComentario().trim() : null,
                publicar
        );

        return EvidenciaResponse.fromEntity(evidenciaRepository.save(nueva));
    }

    // Solo devuelve evidencias donde el estudiante acepto publicar en galeria
    @Transactional(readOnly = true)
    public List<EvidenciaResponse> listarGaleriaPublica() {
        return evidenciaRepository.findByPublicaEnGaleriaTrueOrderByFechaSubidaDesc()
                .stream()
                .map(EvidenciaResponse::fromEntity)
                .toList();
    }

    // Evidencias de un curso (solo Admin puede ver todas, incluidas las privadas, para validacion)
    @Transactional(readOnly = true)
    public List<EvidenciaResponse> listarPorCurso(Long cursoId, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo el administrador puede revisar todas las validaciones privadas de un curso"
            );
        }

        return evidenciaRepository.findByCursoIdOrderByFechaSubidaDesc(cursoId)
                .stream()
                .map(EvidenciaResponse::fromEntity)
                .toList();
    }

    // El estudiante ve todas sus propias evidencias (publicas y privadas) o el Admin ve las de un usuario
    @Transactional(readOnly = true)
    public List<EvidenciaResponse> listarPorUsuario(Long usuarioId, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin() && !solicitante.getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo puedes consultar tus propias evidencias"
            );
        }

        return evidenciaRepository.findByUsuarioIdOrderByFechaSubidaDesc(usuarioId)
                .stream()
                .map(EvidenciaResponse::fromEntity)
                .toList();
    }

    // Permite al estudiante aceptar o retirar su foto de la galeria publica en cualquier momento
    @Transactional
    public EvidenciaResponse cambiarVisibilidadGaleria(Long id, VisibilidadGaleriaRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        Evidencia evidencia = evidenciaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evidencia no encontrada"));

        validarPropietarioOAdmin(evidencia, solicitante);

        evidencia.setPublicaEnGaleria(request.getPublicaEnGaleria());
        return EvidenciaResponse.fromEntity(evidenciaRepository.save(evidencia));
    }

    @Transactional
    public void eliminar(Long id, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        Evidencia evidencia = evidenciaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evidencia no encontrada"));

        validarPropietarioOAdmin(evidencia, solicitante);
        evidenciaRepository.delete(evidencia);
    }
}