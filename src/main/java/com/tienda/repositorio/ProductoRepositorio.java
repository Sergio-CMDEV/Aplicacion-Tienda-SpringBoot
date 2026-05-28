package com.tienda.repositorio;

import com.tienda.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface ProductoRepositorio extends JpaRepository<Producto, String> {

    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:texto% AND p.stock > :stock")
    List<Producto> buscarPorNombreYStockMinimo(@Param("texto") String texto, @Param("stock") int stock);

    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :min AND :max")
    List<Producto> buscarPorRangoDePrecio(@Param("min") BigDecimal min, @Param("max") BigDecimal max);

    @Query("SELECT p FROM Producto p WHERE p.stock > :stock")
    List<Producto> buscarConStockMayorQue(@Param("stock") int stock);

    @Query("SELECT p FROM Producto p WHERE p.nombre LIKE %:texto%")
    List<Producto> buscarPorNombre(@Param("texto") String texto);

    @Query("SELECT p FROM Producto p WHERE p.categoria.nombre = :nombreCategoria")
    List<Producto> buscarPorCategoria(@Param("nombreCategoria") String nombreCategoria);

}