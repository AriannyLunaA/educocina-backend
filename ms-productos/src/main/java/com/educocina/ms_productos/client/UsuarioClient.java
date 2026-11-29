package com.educocina.ms_productos.client;

import com.educocina.ms_productos.dto.UsuarioExternoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class UsuarioClient {

    private final RestClient restClient;

    public UsuarioClient(@Value("${ms.usuarios.url}") String msUsuariosUrl) {
        this.restClient = RestClient.create(msUsuariosUrl);
    }

    public UsuarioExternoDto obtenerUsuarioPorId(Long usuarioId) {
        try {
            UsuarioExternoDto usuario = restClient.get()
                    .uri("/api/usuarios/{id}", usuarioId)
                    .retrieve()
                    .body(UsuarioExternoDto.class);

            if (usuario == null) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario no encontrado");
            }
            return usuario;
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "El usuario solicitante no existe");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No se pudo conectar con ms-usuarios para validar el usuario"
            );
        }
    }
}