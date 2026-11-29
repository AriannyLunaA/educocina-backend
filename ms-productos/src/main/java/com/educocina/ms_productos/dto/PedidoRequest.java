package com.educocina.ms_productos.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class PedidoRequest {

    private Long cursoId;

    @NotEmpty(message = "Debes incluir al menos un producto en el pedido")
    private List<Long> productoIds;

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public List<Long> getProductoIds() { return productoIds; }
    public void setProductoIds(List<Long> productoIds) { this.productoIds = productoIds; }
}
