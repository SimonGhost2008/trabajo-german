package com.example.tiendaya.service;

import com.example.tiendaya.model.Producto;
import com.example.tiendaya.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listar(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            return productoRepository.findAll();
        }
        return productoRepository.findByCategoriaIgnoreCase(categoria);
    }

    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    public Producto crear(Producto producto) {
        producto.setId(null); // fuerza a que sea un INSERT nuevo
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto existente = obtener(id); // lanza 404 si no existe
        existente.setNombre(datos.getNombre());
        existente.setPrecio(datos.getPrecio());
        existente.setCategoria(datos.getCategoria());
        existente.setStock(datos.getStock());
        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = obtener(id); // lanza 404 si no existe
        productoRepository.delete(existente);
    }
}
