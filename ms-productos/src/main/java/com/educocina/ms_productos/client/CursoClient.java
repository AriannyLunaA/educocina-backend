package com.educocina.ms_productos.client;

import com.educocina.ms_productos.dto.CursoExternoDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class CursoClient {

    private final RestClient restClient;

    public CursoClient(@Value("${ms.cursos.url}") String msCursosUrl) {
        this.restClient = RestClient.create(msCursosUrl);
    }

    public CursoExternoDto obtenerCursoPorId(Long cursoId) {
        try {
            CursoExternoDto curso = restClient.get()
                    .uri("/api/cursos/{id}", cursoId)
                    .retrieve()
                    .body(CursoExternoDto.class);

            if (curso == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado");
            }
            return curso;
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "El curso indicado no existe en ms-cursos");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "No se pudo conectar con ms-cursos para validar el curso"
            );
        }
    }
}