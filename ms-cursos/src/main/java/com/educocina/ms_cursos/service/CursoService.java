package com.educocina.ms_cursos.service;

import com.educocina.ms_cursos.client.UsuarioClient;
import com.educocina.ms_cursos.dto.ActualizarCursoRequest;
import com.educocina.ms_cursos.dto.CursoRequest;
import com.educocina.ms_cursos.dto.CursoResponse;
import com.educocina.ms_cursos.dto.UsuarioExternoDto;
import com.educocina.ms_cursos.model.Curso;
import com.educocina.ms_cursos.repository.CursoRepository;
import com.educocina.ms_cursos.repository.EvidenciaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final EvidenciaRepository evidenciaRepository;
    private final UsuarioClient usuarioClient;

    public CursoService(CursoRepository cursoRepository,
                        EvidenciaRepository evidenciaRepository,
                        UsuarioClient usuarioClient) {
        this.cursoRepository = cursoRepository;
        this.evidenciaRepository = evidenciaRepository;
        this.usuarioClient = usuarioClient;
    }

    private void validarAutorOAdmin(Curso curso, UsuarioExternoDto solicitante) {
        if (!solicitante.isAdmin() && !curso.getAutorId().equals(solicitante.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Acceso denegado: solo el autor del curso o un administrador puede modificarlo"
            );
        }
    }

    public List<CursoResponse> listar(String categoria, String nivel) {
        List<Curso> cursos;
        if (categoria != null && !categoria.isBlank()) {
            cursos = cursoRepository.findByCategoriaIgnoreCase(categoria.trim());
        } else if (nivel != null && !nivel.isBlank()) {
            cursos = cursoRepository.findByNivelIgnoreCase(nivel.trim());
        } else {
            cursos = cursoRepository.findAll();
        }
        return cursos.stream().map(CursoResponse::fromEntity).toList();
    }

    public CursoResponse obtenerPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));
        return CursoResponse.fromEntity(curso);
    }

    public CursoResponse crear(CursoRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);

        if (!solicitante.isAdmin() && !solicitante.isPuedeSubirVideos()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No tienes permiso para subir cursos o videos. Solicita autorizacion al administrador"
            );
        }

        Curso nuevo = new Curso(
                request.getTitulo().trim(),
                request.getDescripcion().trim(),
                request.getCategoria().trim(),
                request.getNivel().trim(),
                request.getDuracionMinutos(),
                request.getVideoUrl().trim(),
                request.getImagenUrl() != null ? request.getImagenUrl().trim() : null,
                solicitante.getId(),
                solicitante.getNombre()
        );

        return CursoResponse.fromEntity(cursoRepository.save(nuevo));
    }

    public CursoResponse actualizarCompleto(Long id, CursoRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        validarAutorOAdmin(curso, solicitante);

        curso.setTitulo(request.getTitulo().trim());
        curso.setDescripcion(request.getDescripcion().trim());
        curso.setCategoria(request.getCategoria().trim());
        curso.setNivel(request.getNivel().trim());
        curso.setDuracionMinutos(request.getDuracionMinutos());
        curso.setVideoUrl(request.getVideoUrl().trim());
        curso.setImagenUrl(request.getImagenUrl() != null ? request.getImagenUrl().trim() : null);

        return CursoResponse.fromEntity(cursoRepository.save(curso));
    }

    public CursoResponse actualizarParcial(Long id, ActualizarCursoRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        validarAutorOAdmin(curso, solicitante);

        if (request.getTitulo() != null && !request.getTitulo().isBlank()) {
            curso.setTitulo(request.getTitulo().trim());
        }
        if (request.getDescripcion() != null && !request.getDescripcion().isBlank()) {
            curso.setDescripcion(request.getDescripcion().trim());
        }
        if (request.getCategoria() != null && !request.getCategoria().isBlank()) {
            curso.setCategoria(request.getCategoria().trim());
        }
        if (request.getNivel() != null && !request.getNivel().isBlank()) {
            curso.setNivel(request.getNivel().trim());
        }
        if (request.getDuracionMinutos() != null && request.getDuracionMinutos() > 0) {
            curso.setDuracionMinutos(request.getDuracionMinutos());
        }
        if (request.getVideoUrl() != null && !request.getVideoUrl().isBlank()) {
            curso.setVideoUrl(request.getVideoUrl().trim());
        }
        if (request.getImagenUrl() != null && !request.getImagenUrl().isBlank()) {
            curso.setImagenUrl(request.getImagenUrl().trim());
        }

        return CursoResponse.fromEntity(cursoRepository.save(curso));
    }

    @Transactional
    public void eliminar(Long id, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        validarAutorOAdmin(curso, solicitante);

        evidenciaRepository.deleteByCursoId(id);
        cursoRepository.delete(curso);
    }
}