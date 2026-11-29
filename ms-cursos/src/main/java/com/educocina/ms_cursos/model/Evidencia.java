package com.educocina.ms_cursos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evidencias")
public class Evidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "usuario_nombre", nullable = false, length = 100)
    private String usuarioNombre;

    @Column(name = "imagen_url", nullable = false, length = 500)
    private String imagenUrl;

    @Column(length = 500)
    private String comentario;

    @Column(name = "publica_en_galeria", nullable = false)
    private boolean publicaEnGaleria = false;

    @Column(name = "fecha_subida", nullable = false)
    private LocalDateTime fechaSubida;

    public Evidencia() {
    }

    public Evidencia(Curso curso, Long usuarioId, String usuarioNombre,
                     String imagenUrl, String comentario, boolean publicaEnGaleria) {
        this.curso = curso;
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.imagenUrl = imagenUrl;
        this.comentario = comentario;
        this.publicaEnGaleria = publicaEnGaleria;
        this.fechaSubida = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.fechaSubida == null) {
            this.fechaSubida = LocalDateTime.now();
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public boolean isPublicaEnGaleria() { return publicaEnGaleria; }
    public void setPublicaEnGaleria(boolean publicaEnGaleria) { this.publicaEnGaleria = publicaEnGaleria; }

    public LocalDateTime getFechaSubida() { return fechaSubida; }
    public void setFechaSubida(LocalDateTime fechaSubida) { this.fechaSubida = fechaSubida; }
}
