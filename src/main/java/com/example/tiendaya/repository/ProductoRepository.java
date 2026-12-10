package com.example.tiendaya.repository;

import com.example.tiendaya.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Filtrar por categoría: GET /api/productos?categoria=bebidas
    List<Producto> findByCategoriaIgnoreCase(String categoria);
}
