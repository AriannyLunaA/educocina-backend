package com.educocina.ms_cursos.dto;

import com.educocina.ms_cursos.model.Curso;
import java.time.LocalDateTime;

public class CursoResponse {

    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String nivel;
    private Integer duracionMinutos;
    private String videoUrl;
    private String imagenUrl;
    private Long autorId;
    private String autorNombre;
    private LocalDateTime fechaCreacion;

    public CursoResponse(Long id, String titulo, String descripcion, String categoria,
                         String nivel, Integer duracionMinutos, String videoUrl,
                         String imagenUrl, Long autorId, String autorNombre,
                         LocalDateTime fechaCreacion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.nivel = nivel;
        this.duracionMinutos = duracionMinutos;
        this.videoUrl = videoUrl;
        this.imagenUrl = imagenUrl;
        this.autorId = autorId;
        this.autorNombre = autorNombre;
        this.fechaCreacion = fechaCreacion;
    }

    public static CursoResponse fromEntity(Curso curso) {
        return new CursoResponse(
                curso.getId(),
                curso.getTitulo(),
                curso.getDescripcion(),
                curso.getCategoria(),
                curso.getNivel(),
                curso.getDuracionMinutos(),
                curso.getVideoUrl(),
                curso.getImagenUrl(),
                curso.getAutorId(),
                curso.getAutorNombre(),
                curso.getFechaCreacion()
        );
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public String getNivel() { return nivel; }
    public Integer getDuracionMinutos() { return duracionMinutos; }
    public String getVideoUrl() { return videoUrl; }
    public String getImagenUrl() { return imagenUrl; }
    public Long getAutorId() { return autorId; }
    public String getAutorNombre() { return autorNombre; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
}