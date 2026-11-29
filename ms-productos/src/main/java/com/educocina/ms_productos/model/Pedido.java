package com.educocina.ms_productos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "usuario_nombre", nullable = false, length = 100)
    private String usuarioNombre;

    @Column(name = "curso_id")
    private Long cursoId;

    @Column(name = "curso_titulo", length = 150)
    private String cursoTitulo;

    @Column(name = "detalle_productos", nullable = false, length = 1000)
    private String detalleProductos;

    @Column(name = "cantidad_productos", nullable = false)
    private Integer cantidadProductos;

    @Column(nullable = false)
    private Integer total;

    @Column(nullable = false, length = 30)
    private String estado = "CONFIRMADO";

    @Column(name = "fecha_pedido", nullable = false)
    private LocalDateTime fechaPedido;

    public Pedido() {
    }

    public Pedido(Long usuarioId, String usuarioNombre, Long cursoId, String cursoTitulo,
                  String detalleProductos, Integer cantidadProductos, Integer total, String estado) {
        this.usuarioId = usuarioId;
        this.usuarioNombre = usuarioNombre;
        this.cursoId = cursoId;
        this.cursoTitulo = cursoTitulo;
        this.detalleProductos = detalleProductos;
        this.cantidadProductos = cantidadProductos;
        this.total = total;
        this.estado = estado;
        this.fechaPedido = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.fechaPedido == null) {
            this.fechaPedido = LocalDateTime.now();
        }
        if (this.estado == null || this.estado.isBlank()) {
            this.estado = "CONFIRMADO";
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }

    public String getCursoTitulo() { return cursoTitulo; }
    public void setCursoTitulo(String cursoTitulo) { this.cursoTitulo = cursoTitulo; }

    public String getDetalleProductos() { return detalleProductos; }
    public void setDetalleProductos(String detalleProductos) { this.detalleProductos = detalleProductos; }

    public Integer getCantidadProductos() { return cantidadProductos; }
    public void setCantidadProductos(Integer cantidadProductos) { this.cantidadProductos = cantidadProductos; }

    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }
}