package com.educocina.ms_productos.dto;

import jakarta.validation.constraints.NotBlank;

public class ActualizarEstadoPedidoRequest {

    @NotBlank(message = "El estado es obligatorio (CONFIRMADO, PREPARANDO, ENTREGADO, CANCELADO)")
    private String estado;

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}