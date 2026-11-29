package com.educocina.ms_productos.dto;

public class ActualizarProductoRequest {

    private String nombre;
    private String descripcion;
    private String marca;
    private Boolean esMasterMartini;
    private String categoria;
    private Integer precio;
    private Integer stock;
    private String imagenUrl;
    private Long cursoId;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public Boolean getEsMasterMartini() { return esMasterMartini; }
    public void setEsMasterMartini(Boolean esMasterMartini) { this.esMasterMartini = esMasterMartini; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Integer getPrecio() { return precio; }
    public void setPrecio(Integer precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public Long getCursoId() { return cursoId; }
    public void setCursoId(Long cursoId) { this.cursoId = cursoId; }
}