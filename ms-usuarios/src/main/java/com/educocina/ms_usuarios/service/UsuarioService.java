package com.educocina.ms_usuarios.service;

import com.educocina.ms_usuarios.dto.*;
import com.educocina.ms_usuarios.model.Usuario;
import com.educocina.ms_usuarios.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // --- VALIDACIONES DE PERMISOS ---

    private Usuario obtenerSolicitante(Long solicitanteId) {
        return usuarioRepository.findById(solicitanteId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "El usuario solicitante no existe"
                ));
    }

    private void validarEsAdmin(Long solicitanteId) {
        Usuario solicitante = obtenerSolicitante(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Acceso denegado: solo un administrador puede realizar esta acción"
            );
        }
    }

    private void validarPropietarioOAdmin(Long objetivoId, Long solicitanteId) {
        Usuario solicitante = obtenerSolicitante(solicitanteId);
        if (!solicitante.getId().equals(objetivoId) && !solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "Acceso denegado: solo puedes modificar o eliminar tu propia cuenta"
            );
        }
    }

    // --- OPERACIONES DE AUTENTICACIÓN Y LECTURA ---

    public UsuarioResponse registrar(RegistroRequest request) {
        String emailLimpio = request.getEmail().trim().toLowerCase();

        if (usuarioRepository.existsByEmailIgnoreCase(emailLimpio)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está registrado");
        }

        Usuario nuevo = new Usuario(
                request.getNombre().trim(),
                emailLimpio,
                request.getPassword(),
                false,
                false
        );

        return UsuarioResponse.fromEntity(usuarioRepository.save(nuevo));
    }

    public UsuarioResponse login(LoginRequest request) {
        String emailLimpio = request.getEmail().trim().toLowerCase();

        Usuario usuario = usuarioRepository.findByEmailIgnoreCase(emailLimpio)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"
                ));

        if (!usuario.getPassword().equals(request.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"
            );
        }

        return UsuarioResponse.fromEntity(usuario);
    }

    public UsuarioResponse obtenerPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));
        return UsuarioResponse.fromEntity(usuario);
    }

    public List<UsuarioResponse> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponse::fromEntity)
                .toList();
    }

    // --- OPERACIONES DEL ESTUDIANTE Y ADMINISTRADOR ---

    // Estudiante edita su propio nombre (o Admin edita el nombre de un usuario)
    public UsuarioResponse actualizarNombre(Long id, ActualizarNombreRequest request, Long solicitanteId) {
        validarPropietarioOAdmin(id, solicitanteId);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));

        usuario.setNombre(request.getNombre().trim());
        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    // Solo Admin autoriza o quita permiso para subir videos
    public UsuarioResponse actualizarPermisoVideos(Long id, PermisoVideosRequest request, Long solicitanteId) {
        validarEsAdmin(solicitanteId);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));

        usuario.setPuedeSubirVideos(request.getPuedeSubirVideos());
        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    // Solo Admin edita cuenta completa (PUT)
    public UsuarioResponse actualizarCompleto(Long id, ActualizarUsuarioRequest request, Long solicitanteId) {
        validarEsAdmin(solicitanteId);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));

        if (request.getNombre() == null || request.getNombre().isBlank() ||
                request.getEmail() == null || request.getEmail().isBlank() ||
                request.getPassword() == null || request.getPassword().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Para PUT debes enviar nombre, email y password"
            );
        }

        String nuevoEmail = request.getEmail().trim().toLowerCase();
        if (!usuario.getEmail().equalsIgnoreCase(nuevoEmail) &&
                usuarioRepository.existsByEmailIgnoreCase(nuevoEmail)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está en uso");
        }

        usuario.setNombre(request.getNombre().trim());
        usuario.setEmail(nuevoEmail);
        usuario.setPassword(request.getPassword());
        usuario.setAdmin(Boolean.TRUE.equals(request.getAdmin()));
        usuario.setPuedeSubirVideos(Boolean.TRUE.equals(request.getPuedeSubirVideos()));

        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    // Solo Admin edita campos puntuales de una cuenta (PATCH)
    public UsuarioResponse actualizarParcial(Long id, ActualizarUsuarioRequest request, Long solicitanteId) {
        validarEsAdmin(solicitanteId);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));

        if (request.getNombre() != null && !request.getNombre().isBlank()) {
            usuario.setNombre(request.getNombre().trim());
        }

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            String nuevoEmail = request.getEmail().trim().toLowerCase();
            if (!usuario.getEmail().equalsIgnoreCase(nuevoEmail) &&
                    usuarioRepository.existsByEmailIgnoreCase(nuevoEmail)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya está en uso");
            }
            usuario.setEmail(nuevoEmail);
        }

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            usuario.setPassword(request.getPassword());
        }

        if (request.getAdmin() != null) {
            usuario.setAdmin(request.getAdmin());
        }

        if (request.getPuedeSubirVideos() != null) {
            usuario.setPuedeSubirVideos(request.getPuedeSubirVideos());
        }

        return UsuarioResponse.fromEntity(usuarioRepository.save(usuario));
    }

    // Estudiante elimina su propia cuenta O Admin elimina cualquier cuenta
    public void eliminar(Long id, Long solicitanteId) {
        validarPropietarioOAdmin(id, solicitanteId);

        if (!usuarioRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }
}