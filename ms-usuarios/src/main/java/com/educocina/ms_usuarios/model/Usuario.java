package com.educocina.ms_usuarios.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, length = 120)
    private String password;

    @Column(nullable = false)
    private boolean admin = false;

    @Column(name = "puede_subir_videos", nullable = false, columnDefinition = "boolean default false")
    private boolean puedeSubirVideos = false;

    public Usuario() {
    }

    public Usuario(String nombre, String email, String password, boolean admin, boolean puedeSubirVideos) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.admin = admin;
        this.puedeSubirVideos = puedeSubirVideos;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }

    public boolean isPuedeSubirVideos() { return puedeSubirVideos; }
    public void setPuedeSubirVideos(boolean puedeSubirVideos) { this.puedeSubirVideos = puedeSubirVideos; }
}