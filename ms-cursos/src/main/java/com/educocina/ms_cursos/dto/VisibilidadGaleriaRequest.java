package com.educocina.ms_cursos.dto;

import jakarta.validation.constraints.NotNull;

public class VisibilidadGaleriaRequest {

    @NotNull(message = "Debes indicar true o false en publicaEnGaleria")
    private Boolean publicaEnGaleria;

    public Boolean getPublicaEnGaleria() { return publicaEnGaleria; }
    public void setPublicaEnGaleria(Boolean publicaEnGaleria) { this.publicaEnGaleria = publicaEnGaleria; }
}