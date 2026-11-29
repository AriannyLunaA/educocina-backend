package com.educocina.ms_cursos.dto;

import com.educocina.ms_cursos.model.Evidencia;
import java.time.LocalDateTime;

public class EvidenciaResponse {

    private Long id;
    private Long cursoId;
    private String cursoTitulo;
    private Long usuarioId;
    private String usuarioNombre;
    private String imagenUrl;
    private String comentario;
    private boolean publicaEnGaleria;
    private LocalDateTime fechaSubida;

    public EvidenciaResponse(Long id, Long cursoId, String cursoTitulo, Long usuarioId,
                             String usuarioNombre, String imagenUrl, String comentario,
                             boolean publicaEnGaleria, LocalDateTime fechaSubida) {
        this.id = id;
        this.cursoId = cursoId;
        this.cursoTitulo = cursoTitulo;
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.imagenUrl = imagenUrl;
        this.comentario = comentario;
        this.publicaEnGaleria = publicaEnGaleria;
        this.fechaSubida = fechaSubida;
    }

    public static EvidenciaResponse fromEntity(Evidencia evidencia) {
        return new EvidenciaResponse(
                evidencia.getId(),
                evidencia.getCurso().getId(),
                evidencia.getCurso().getTitulo(),
                evidencia.getUsuarioId(),
                evidencia.getUsuarioNombre(),
                evidencia.getImagenUrl(),
                evidencia.getComentario(),
                evidencia.isPublicaEnGaleria(),
                evidencia.getFechaSubida()
        );
    }

    public Long getId() { return id; }
    public Long getCursoId() { return cursoId; }
    public String getCursoTitulo() { return cursoTitulo; }
    public Long getUsuarioId() { return usuarioId; }
    public String getUsuarioNombre() { return usuarioNombre; }
    public String getImagenUrl() { return imagenUrl; }
    public String getComentario() { return comentario; }
    public boolean isPublicaEnGaleria() { return publicaEnGaleria; }
    public LocalDateTime getFechaSubida() { return fechaSubida; }
}