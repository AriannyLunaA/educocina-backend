package com.educocina.ms_productos.controller;

import com.educocina.ms_productos.dto.ActualizarProductoRequest;
import com.educocina.ms_productos.dto.ProductoRequest;
import com.educocina.ms_productos.dto.ProductoResponse;
import com.educocina.ms_productos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponse>> listar(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) Boolean soloMasterMartini) {
        return ResponseEntity.ok(productoService.listar(categoria, soloMasterMartini));
    }

    @GetMapping("/curso/{cursoId}")
    public ResponseEntity<List<ProductoResponse>> listarPorCurso(@PathVariable Long cursoId) {
        return ResponseEntity.ok(productoService.listarPorCurso(cursoId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoService.crear(request, solicitanteId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizarCompleto(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @Valid @RequestBody ProductoRequest request) {
        return ResponseEntity.ok(productoService.actualizarCompleto(id, request, solicitanteId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProductoResponse> actualizarParcial(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId,
            @RequestBody ActualizarProductoRequest request) {
        return ResponseEntity.ok(productoService.actualizarParcial(id, request, solicitanteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminar(
            @PathVariable Long id,
            @RequestHeader("X-Usuario-Id") Long solicitanteId) {
        productoService.eliminar(id, solicitanteId);
        return ResponseEntity.ok(Map.of("mensaje", "Producto eliminado correctamente"));
    }
}