package com.educocina.ms_productos.dto;

public class UsuarioExternoDto {

    private Long id;
    private String nombre;
    private String email;
    private boolean admin;
    private boolean puedeSubirVideos;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public boolean isAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }

    public boolean isPuedeSubirVideos() { return puedeSubirVideos; }
    public void setPuedeSubirVideos(boolean puedeSubirVideos) { this.puedeSubirVideos = puedeSubirVideos; }
}