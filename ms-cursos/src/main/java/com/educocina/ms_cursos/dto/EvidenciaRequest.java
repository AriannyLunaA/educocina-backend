package com.educocina.ms_cursos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EvidenciaRequest {

    @NotNull(message = "El id del curso es obligatorio")
    private Long cursoId;

    @NotBlank(message = "La URL de la imagen (AWS S3) es obligatoria")
    private String imagenUrl;

    private String comentario;

    private Boolean publicaEnGaleria = false;

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public Boolean getPublicaEnGaleria() { return publicaEnGaleria; }
    public void setPublicaEnGaleria(Boolean publicaEnGaleria) { this.publicaEnGaleria = publicaEnGaleria; }
}