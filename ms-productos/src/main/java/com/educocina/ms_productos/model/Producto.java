package com.educocina.ms_productos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 600)
    private String descripcion;

    @Column(nullable = false, length = 80)
    private String marca;

    @Column(name = "es_master_martini", nullable = false)
    private boolean esMasterMartini = false;

    @Column(nullable = false, length = 60)
    private String categoria;

    @Column(nullable = false)
    private Integer precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(name = "imagen_url", length = 500)
    private String imagenUrl;

    @Column(name = "curso_id")
    private Long cursoId;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, String marca, boolean esMasterMartini,
                    String categoria, Integer precio, Integer stock, String imagenUrl, Long cursoId) {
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

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public boolean isEsMasterMartini() { return esMasterMartini; }
    public void setEsMasterMartini(boolean esMasterMartini) { this.esMasterMartini = esMasterMartini; }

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