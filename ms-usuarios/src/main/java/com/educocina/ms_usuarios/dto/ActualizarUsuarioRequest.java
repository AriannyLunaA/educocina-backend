package com.educocina.ms_usuarios.dto;

public class ActualizarUsuarioRequest {

    private String nombre;
    private String email;
    private String password;
    private Boolean admin;
    private Boolean puedeSubirVideos;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Boolean getAdmin() { return admin; }
    public void setAdmin(Boolean admin) { this.admin = admin; }

    public Boolean getPuedeSubirVideos() { return puedeSubirVideos; }
    public void setPuedeSubirVideos(Boolean puedeSubirVideos) { this.puedeSubirVideos = puedeSubirVideos; }
}