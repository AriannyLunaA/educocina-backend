package com.educocina.ms_usuarios.dto;

import com.educocina.ms_usuarios.model.Usuario;

public class UsuarioResponse {

    private Long id;
    private String nombre;
    private String email;
    private boolean admin;
    private boolean puedeSubirVideos;

    public UsuarioResponse(Long id, String nombre, String email, boolean admin, boolean puedeSubirVideos) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.admin = admin;
        this.puedeSubirVideos = puedeSubirVideos;
    }

    public static UsuarioResponse fromEntity(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.isAdmin(),
                usuario.isPuedeSubirVideos()
        );
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public boolean isAdmin() { return admin; }
    public boolean isPuedeSubirVideos() { return puedeSubirVideos; }
}