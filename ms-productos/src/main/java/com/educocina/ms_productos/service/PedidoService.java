package com.educocina.ms_productos.service;

import com.educocina.ms_productos.client.CursoClient;
import com.educocina.ms_productos.client.UsuarioClient;
import com.educocina.ms_productos.dto.ActualizarEstadoPedidoRequest;
import com.educocina.ms_productos.dto.CursoExternoDto;
import com.educocina.ms_productos.dto.PedidoRequest;
import com.educocina.ms_productos.dto.PedidoResponse;
import com.educocina.ms_productos.dto.UsuarioExternoDto;
import com.educocina.ms_productos.model.Pedido;
import com.educocina.ms_productos.model.Producto;
import com.educocina.ms_productos.repository.PedidoRepository;
import com.educocina.ms_productos.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioClient usuarioClient;
    private final CursoClient cursoClient;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoRepository productoRepository,
                         UsuarioClient usuarioClient,
                         CursoClient cursoClient) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.usuarioClient = usuarioClient;
        this.cursoClient = cursoClient;
    }

    // Boton principal del curso: compra todo el paquete de insumos del curso en 1 clic
    @Transactional
    public PedidoResponse comprarPaqueteCurso(Long cursoId, Long solicitanteId) {
        UsuarioExternoDto comprador = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        CursoExternoDto curso = cursoClient.obtenerCursoPorId(cursoId);

        List<Producto> insumos = productoRepository.findByCursoIdOrderByEsMasterMartiniDescNombreAsc(cursoId);
        if (insumos.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Este curso aun no tiene un paquete de insumos asignado"
            );
        }

        return procesarYGuardarPedido(comprador, curso.getId(), curso.getTitulo(), insumos);
    }

    // Compra personalizada de una lista de productos (opcionalmente asociada a un curso)
    @Transactional
    public PedidoResponse crearPedidoPersonalizado(PedidoRequest request, Long solicitanteId) {
        UsuarioExternoDto comprador = usuarioClient.obtenerUsuarioPorId(solicitanteId);

        Long cursoId = null;
        String cursoTitulo = null;
        if (request.getCursoId() != null) {
            CursoExternoDto curso = cursoClient.obtenerCursoPorId(request.getCursoId());
            cursoId = curso.getId();
            cursoTitulo = curso.getTitulo();
        }

        List<Producto> productosSeleccionados = new ArrayList<>();
        for (Long productoId : request.getProductoIds()) {
            Producto producto = productoRepository.findById(productoId)
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Producto no encontrado con ID: " + productoId
                    ));
            productosSeleccionados.add(producto);
        }

        return procesarYGuardarPedido(comprador, cursoId, cursoTitulo, productosSeleccionados);
    }

    private PedidoResponse procesarYGuardarPedido(UsuarioExternoDto comprador,
                                                  Long cursoId,
                                                  String cursoTitulo,
                                                  List<Producto> productos) {
        int total = 0;

        for (Producto producto : productos) {
            if (producto.getStock() <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Sin stock disponible para el producto: " + producto.getNombre()
                );
            }
            producto.setStock(producto.getStock() - 1);
            productoRepository.save(producto);
            total += producto.getPrecio();
        }

        String detalle = productos.stream()
                .map(p -> p.getNombre() + " [" + p.getMarca() + "] ($" + p.getPrecio() + ")")
                .collect(Collectors.joining(", "));

        Pedido pedido = new Pedido(
                comprador.getId(),
                comprador.getNombre(),
                cursoId,
                cursoTitulo,
                detalle,
                productos.size(),
                total,
                "CONFIRMADO"
        );

        return PedidoResponse.fromEntity(pedidoRepository.save(pedido));
    }

    public List<PedidoResponse> listarTodos(Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede ver el historial completo de ventas"
            );
        }
        return pedidoRepository.findAllByOrderByFechaPedidoDesc()
                .stream()
                .map(PedidoResponse::fromEntity)
                .toList();
    }

    public List<PedidoResponse> listarPorUsuario(Long usuarioId, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin() && !solicitante.getId().equals(usuarioId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo puedes consultar tu propio historial de pedidos"
            );
        }
        return pedidoRepository.findByUsuarioIdOrderByFechaPedidoDesc(usuarioId)
                .stream()
                .map(PedidoResponse::fromEntity)
                .toList();
    }

    public List<PedidoResponse> listarPorCurso(Long cursoId, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede consultar las ventas por curso"
            );
        }
        return pedidoRepository.findByCursoIdOrderByFechaPedidoDesc(cursoId)
                .stream()
                .map(PedidoResponse::fromEntity)
                .toList();
    }

    public PedidoResponse cambiarEstado(Long id, ActualizarEstadoPedidoRequest request, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede actualizar el estado de un pedido"
            );
        }

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));

        pedido.setEstado(request.getEstado().trim().toUpperCase());
        return PedidoResponse.fromEntity(pedidoRepository.save(pedido));
    }

    public void eliminar(Long id, Long solicitanteId) {
        UsuarioExternoDto solicitante = usuarioClient.obtenerUsuarioPorId(solicitanteId);
        if (!solicitante.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo un administrador puede eliminar registros de pedidos"
            );
        }

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));

        pedidoRepository.delete(pedido);
    }
}