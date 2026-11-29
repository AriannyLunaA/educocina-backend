package com.educocina.ms_cursos.controller;

import com.educocina.ms_cursos.dto.ActualizarCursoRequest;
import com.educocina.ms_cursos.dto.CursoRequest;
import com.educocina.ms_cursos.dto.CursoResponse;
import com.educocina.ms_cursos.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin(origins = "*")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public ResponseEntity<List<CursoResponse>> listar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String nivel) {
        return ResponseEntity.ok(cursoService.listar(categoria, nivel));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<CursoResponse> crear(
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody CursoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cursoService.crear(request, solicitanteId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoResponse> actualizarCompleto(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody CursoRequest request) {
        return ResponseEntity.ok(cursoService.actualizarCompleto(id, request, solicitanteId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CursoResponse> actualizarParcial(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @RequestBody ActualizarCursoRequest request) {
        return ResponseEntity.ok(cursoService.actualizarParcial(id, request, solicitanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        cursoService.eliminar(id, solicitanteId);
        return ResponseEntity.ok(Map.of("mensaje", "Curso eliminado correctamente"));
    }
}