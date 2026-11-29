package com.educocina.ms_productos.dto;

import com.educocina.ms_productos.model.Pedido;
import java.time.LocalDateTime;

public class PedidoResponse {

    private Long id;
    private Long usuarioId;
    private String usuarioNombre;
    private Long cursoId;
    private String cursoTitulo;
    private String detalleProductos;
    private Integer cantidadProductos;
    private Integer total;
    private String estado;
    private LocalDateTime fechaPedido;

    public PedidoResponse(Long id, Long usuarioId, String usuarioNombre, Long cursoId,
                          String cursoTitulo, String detalleProductos, Integer cantidadProductos,
                          Integer total, String estado, LocalDateTime fechaPedido) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.cursoId = cursoId;
        this.cursoTitulo = cursoTitulo;
        this.detalleProductos = detalleProductos;
        this.cantidadProductos = cantidadProductos;
        this.total = total;
        this.estado = estado;
        this.fechaPedido = fechaPedido;
    }

    public static PedidoResponse fromEntity(Pedido pedido) {
        return new PedidoResponse(
                pedido.getId(),
                pedido.getUsuarioId(),
                pedido.getUsuarioNombre(),
                pedido.getCursoId(),
                pedido.getCursoTitulo(),
                pedido.getDetalleProductos(),
                pedido.getCantidadProductos(),
                pedido.getTotal(),
                pedido.getEstado(),
                pedido.getFechaPedido()
        );
    }

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getUsuarioNombre() { return usuarioNombre; }
    public Long getCursoId() { return cursoId; }
    public String getCursoTitulo() { return cursoTitulo; }
    public String getDetalleProductos() { return detalleProductos; }
    public Integer getCantidadProductos() { return cantidadProductos; }
    public Integer getTotal() { return total; }
    public String getEstado() { return estado; }
    public LocalDateTime getFechaPedido() { return fechaPedido; }
}