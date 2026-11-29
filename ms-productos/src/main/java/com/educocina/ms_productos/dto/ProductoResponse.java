package com.educocina.ms_productos.dto;

import com.educocina.ms_productos.model.Producto;

public class ProductoResponse {

    private Long id;
    private String nombre;
    private String descripcion;
    private String marca;
    private boolean esMasterMartini;
    private String categoria;
    private Integer precio;
    private Integer stock;
    private String imagenUrl;
    private Long cursoId;

    public ProductoResponse(Long id, String nombre, String descripcion, String marca,
                            boolean esMasterMartini, String categoria, Integer precio,
                            Integer stock, String imagenUrl, Long cursoId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.marca = marca;
        this.esMasterMartini = esMasterMartini;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.imagenUrl = imagenUrl;
        this.cursoId = cursoId;
    }

    public static ProductoResponse fromEntity(Producto producto) {
        return new ProductoResponse(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getMarca(),
                producto.isEsMasterMartini(),
                producto.getCategoria(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getImagenUrl(),
                producto.getCursoId()
        );
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getMarca() { return marca; }
    public boolean isEsMasterMartini() { return esMasterMartini; }
    public String getCategoria() { return categoria; }
    public Integer getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public String getImagenUrl() { return imagenUrl; }
    public Long getCursoId() { return cursoId; }
}