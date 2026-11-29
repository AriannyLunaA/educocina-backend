package com.educocina.ms_productos.controller;

import com.educocina.ms_productos.dto.ActualizarEstadoPedidoRequest;
import com.educocina.ms_productos.dto.PedidoRequest;
import com.educocina.ms_productos.dto.PedidoResponse;
import com.educocina.ms_productos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/paquete-curso/{cursoId}")
    public ResponseEntity<PedidoResponse> comprarPaqueteCurso(
            @PathVariable Long cursoId,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.comprarPaqueteCurso(cursoId, solicitanteId));
    }

    @PostMapping
    public ResponseEntity<PedidoResponse> crearPedidoPersonalizado(
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody PedidoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(pedidoService.crearPedidoPersonalizado(request, solicitanteId));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listarTodos(
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.ok(pedidoService.listarTodos(solicitanteId));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<PedidoResponse>> listarPorUsuario(
            @PathVariable Long usuarioId,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.ok(pedidoService.listarPorUsuario(usuarioId, solicitanteId));
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<PedidoResponse>> listarPorCurso(
            @PathVariable Long cursoId,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        return ResponseEntity.ok(pedidoService.listarPorCurso(cursoId, solicitanteId));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponse> cambiarEstado(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody ActualizarEstadoPedidoRequest request) {
        return ResponseEntity.ok(pedidoService.cambiarEstado(id, request, solicitanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        pedidoService.eliminar(id, solicitanteId);
        return ResponseEntity.ok(Map.of("mensaje", "Pedido eliminado correctamente"));
    }
}