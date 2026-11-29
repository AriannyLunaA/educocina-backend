package com.educocina.ms_usuarios.dto;

import jakarta.validation.constraints.NotNull;

public class PermisoVideosRequest {

    @NotNull(message = "Debes indicar true o false en puedeSubirVideos")
    private Boolean puedeSubirVideos;

    public Boolean getPuedeSubirVideos() { return puedeSubirVideos; }
    public void setPuedeSubirVideos(Boolean puedeSubirVideos) { this.puedeSubirVideos = puedeSubirVideos; }
}