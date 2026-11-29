package com.educocina.ms_cursos.controller;

import com.educocina.ms_cursos.dto.EvidenciaRequest;
import com.educocina.ms_cursos.dto.EvidenciaResponse;
import com.educocina.ms_cursos.dto.VisibilidadGaleriaRequest;
import com.educocina.ms_cursos.service.EvidenciaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/evidencias")
@CrossOrigin(origins = "*")
public class EvidenciaController {

    private final EvidenciaService evidenciaService;

    public EvidenciaController(EvidenciaService evidenciaService) {
        this.evidenciaService = evidenciaService;
    }

    @PostMapping
    public ResponseEntity<EvidenciaResponse> subir(
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody EvidenciaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(evidenciaService.subirEvidencia(request, solicitanteId));
    }

    @GetMapping("/galeria")
    public ResponseEntity<List<EvidenciaResponse>> listarGaleria() {
        return ResponseEntity.ok(evidenciaService.listarGaleriaPublica());
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<EvidenciaResponse>> listarPorCurso(
            @PathVariable Long cursoId,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.ok(evidenciaService.listarPorCurso(cursoId, solicitanteId));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<EvidenciaResponse>> listarPorUsuario(
            @PathVariable Long usuarioId,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.ok(evidenciaService.listarPorUsuario(usuarioId, solicitanteId));
    }

    @PatchMapping("/{id}/galeria")
    public ResponseEntity<EvidenciaResponse> cambiarVisibilidadGaleria(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody VisibilidadGaleriaRequest request) {
        return ResponseEntity.ok(evidenciaService.cambiarVisibilidadGaleria(id, request, solicitanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        evidenciaService.eliminar(id, solicitanteId);
        return ResponseEntity.ok(Map.of("mensaje", "Evidencia eliminada correctamente"));
    }
}