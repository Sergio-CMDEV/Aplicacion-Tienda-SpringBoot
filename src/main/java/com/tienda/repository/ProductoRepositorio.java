package com.tienda.repository;

import com.tienda.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;
import java.util.List;

public interface ProductoRepositorio extends JpaRepository<Producto, String> {

    // And - por nombre y stock
    List<Producto> findByNombreContainingAndStockGreaterThan(String nombre, int stock);

    // Between - por rango de precio
    List<Producto> findByPrecioBetween(BigDecimal min, BigDecimal max);

    // GreaterThan - por stock
    List<Producto> findByStockGreaterThan(int stock);

    // Containing - por nombre
    List<Producto> findByNombreContaining(String texto);

    // Por categoría
    List<Producto> findByCategoriaNombre(String nombreCategoria);

}