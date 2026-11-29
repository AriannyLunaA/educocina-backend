package com.educocina.ms_usuarios.controller;

import com.educocina.ms_usuarios.dto.ActualizarNombreRequest;
import com.educocina.ms_usuarios.dto.ActualizarUsuarioRequest;
import com.educocina.ms_usuarios.dto.LoginRequest;
import com.educocina.ms_usuarios.dto.PermisoVideosRequest;
import com.educocina.ms_usuarios.dto.RegistroRequest;
import com.educocina.ms_usuarios.dto.UsuarioResponse;
import com.educocina.ms_usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponse> registrar(@Valid @RequestBody RegistroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.registrar(request));
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(usuarioService.login(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    @PatchMapping("/{id}/nombre")
    public ResponseEntity<UsuarioResponse> actualizarNombre(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody ActualizarNombreRequest request) {
        return ResponseEntity.ok(usuarioService.actualizarNombre(id, request, solicitanteId));
    }

    @PatchMapping("/{id}/permiso-videos")
    public ResponseEntity<UsuarioResponse> actualizarPermisoVideos(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody PermisoVideosRequest request) {
        return ResponseEntity.ok(usuarioService.actualizarPermisoVideos(id, request, solicitanteId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizarCompleto(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @RequestBody ActualizarUsuarioRequest request) {
        return ResponseEntity.ok(usuarioService.actualizarCompleto(id, request, solicitanteId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizarParcial(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @RequestBody ActualizarUsuarioRequest request) {
        return ResponseEntity.ok(usuarioService.actualizarParcial(id, request, solicitanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        usuarioService.eliminar(id, solicitanteId);
        return ResponseEntity.ok(Map.of("mensaje", "Cuenta eliminada correctamente"));
    }
}