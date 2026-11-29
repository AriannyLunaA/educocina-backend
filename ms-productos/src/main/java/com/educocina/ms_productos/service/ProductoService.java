package com.educocina.ms_productos.service;

import com.educocina.ms_productos.client.CursoClient;
import com.educocina.ms_productos.client.UsuarioClient;
import com.educocina.ms_productos.dto.ActualizarProductoRequest;
import com.educocina.ms_productos.dto.ProductoRequest;
import com.educocina.ms_productos.dto.ProductoResponse;
import com.educocina.ms_productos.dto.UsuarioExternoDto;
import com.educocina.ms_productos.model.Producto;
import com.educocina.ms_productos.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final UsuarioClient usuarioClient;
    private final CursoClient cursoClient;

    public ProductoService(ProductoRepository productoRepository,
                           UsuarioClient usuarioClient,
                           CursoClient cursoClient) {
        this.productoRepository = productoRepository;
        this.usuarioClient = usuarioClient;
        this.cursoClient = cursoClient;
    }

    private void validarAdmin(Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Acceso denegado: solo un administrador puede gestionar el catalogo de productos"
            );
        }
    }

    private boolean detectarMasterMartini(String marca, Boolean banderaExplicita) {
        if (Boolean.TRUE.equals(banderaExplicita)) {
            return true;
        }
        return marca != null && marca.toLowerCase().contains("master martini");
    }

    public List<ProductoResponse> listar(String categoria, Boolean soloMasterMartini) {
        List<Producto> productos;
        if (Boolean.TRUE.equals(soloMasterMartini)) {
            productos = productoRepository.findByEsMasterMartiniTrueOrderByNombreAsc();
        } else if (categoria != null && !categoria.isBlank()) {
            productos = productoRepository.findByCategoriaIgnoreCaseOrderByEsMasterMartiniDescNombreAsc(categoria.trim());
        } else {
            productos = productoRepository.findAllByOrderByEsMasterMartiniDescNombreAsc();
        }
        return productos.stream().map(ProductoResponse::fromEntity).toList();
    }

    public List<ProductoResponse> listarPorCurso(Long cursoId) {
        return productoRepository.findByCursoIdOrderByEsMasterMartiniDescNombreAsc(cursoId)
                .stream()
                .map(ProductoResponse::fromEntity)
                .toList();
    }

    public ProductoResponse obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        return ProductoResponse.fromEntity(producto);
    }

    public ProductoResponse crear(ProductoRequest request, Long solicitanteId) {
        validarAdmin(solicitanteId);

        if (request.getCursoId() != null) {
            cursoClient.obtenerCursoPorId(request.getCursoId());
        }

        String marcaLimpia = request.getMarca().trim();
        boolean esMM = detectarMasterMartini(marcaLimpia, request.getEsMasterMartini());

        Producto nuevo = new Producto(
                request.getNombre().trim(),
                request.getDescripcion().trim(),
                marcaLimpia,
                esMM,
                request.getCategoria().trim(),
                request.getPrecio(),
                request.getStock(),
                request.getImagenUrl() != null ? request.getImagenUrl().trim() : null,
                request.getCursoId()
        );

        return ProductoResponse.fromEntity(productoRepository.save(nuevo));
    }

    public ProductoResponse actualizarCompleto(Long id, ProductoRequest request, Long solicitanteId) {
        validarAdmin(solicitanteId);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        if (request.getCursoId() != null) {
            cursoClient.obtenerCursoPorId(request.getCursoId());
        }

        String marcaLimpia = request.getMarca().trim();
        producto.setNombre(request.getNombre().trim());
        producto.setDescripcion(request.getDescripcion().trim());
        producto.setMarca(marcaLimpia);
        producto.setEsMasterMartini(detectarMasterMartini(marcaLimpia, request.getEsMasterMartini()));
        producto.setCategoria(request.getCategoria().trim());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setImagenUrl(request.getImagenUrl() != null ? request.getImagenUrl().trim() : null);
        producto.setCursoId(request.getCursoId());

        return ProductoResponse.fromEntity(productoRepository.save(producto));
    }

    public ProductoResponse actualizarParcial(Long id, ActualizarProductoRequest request, Long solicitanteId) {
        validarAdmin(solicitanteId);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        if (request.getNombre() != null && !request.getNombre().isBlank()) {
            producto.setNombre(request.getNombre().trim());
        }
        if (request.getDescripcion() != null && !request.getDescripcion().isBlank()) {
            producto.setDescripcion(request.getDescripcion().trim());
        }
        if (request.getMarca() != null && !request.getMarca().isBlank()) {
            String marcaLimpia = request.getMarca().trim();
            producto.setMarca(marcaLimpia);
            if (request.getEsMasterMartini() == null) {
                producto.setEsMasterMartini(marcaLimpia.toLowerCase().contains("master martini"));
            }
        }
        if (request.getEsMasterMartini() != null) {
            producto.setEsMasterMartini(request.getEsMasterMartini());
        }
        if (request.getCategoria() != null && !request.getCategoria().isBlank()) {
            producto.setCategoria(request.getCategoria().trim());
        }
        if (request.getPrecio() != null && request.getPrecio() > 0) {
            producto.setPrecio(request.getPrecio());
        }
        if (request.getStock() != null && request.getStock() >= 0) {
            producto.setStock(request.getStock());
        }
        if (request.getImagenUrl() != null && !request.getImagenUrl().isBlank()) {
            producto.setImagenUrl(request.getImagenUrl().trim());
        }
        if (request.getCursoId() != null) {
            cursoClient.obtenerCursoPorId(request.getCursoId());
            producto.setCursoId(request.getCursoId());
        }

        return ProductoResponse.fromEntity(productoRepository.save(producto));
    }

    public void eliminar(Long id, Long solicitanteId) {
        validarAdmin(solicitanteId);

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        productoRepository.delete(producto);
    }
}