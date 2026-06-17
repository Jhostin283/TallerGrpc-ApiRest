package com.ejemplo.tienda.service;

import com.ejemplo.tienda.model.Producto;
import com.ejemplo.tienda.repository.ProductoRepository;
import org.springframework.stereotype.Service;

@Service
public class StockService {

    private final ProductoRepository productoRepository;

    public StockService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public void validarStock(Producto producto, Integer cantidad) {
        if (producto.getStock() < cantidad) {
            throw new com.ejemplo.tienda.exception.StockInsuficienteException("Stock insuficiente para el producto: " + producto.getNombre());
        }
    }

    public void descontarStock(Producto producto, Integer cantidad) {
        validarStock(producto, cantidad);
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
    }
}
