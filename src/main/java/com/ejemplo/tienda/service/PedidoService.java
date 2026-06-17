package com.ejemplo.tienda.service;

import com.ejemplo.tienda.dto.CrearPedidoRequest;
import com.ejemplo.tienda.model.Pedido;
import com.ejemplo.tienda.model.Producto;
import com.ejemplo.tienda.repository.PedidoRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoService productoService;
    private final StockService stockService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoService productoService,
                         StockService stockService) {
        this.pedidoRepository = pedidoRepository;
        this.productoService = productoService;
        this.stockService = stockService;
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Pedido crearPedido(CrearPedidoRequest request) {
        Producto producto = productoService.buscarPorId(request.getProductoId());

        stockService.validarStock(producto, request.getCantidad());

        BigDecimal total = producto.getPrecio()
                .multiply(BigDecimal.valueOf(request.getCantidad()));

        stockService.descontarStock(producto, request.getCantidad());

        Pedido pedido = new Pedido(
                request.getCliente(),
                producto.getId(),
                producto.getNombre(),
                request.getCantidad(),
                total,
                "CREADO",
                LocalDateTime.now()
        );

        return pedidoRepository.save(pedido);
    }
}
