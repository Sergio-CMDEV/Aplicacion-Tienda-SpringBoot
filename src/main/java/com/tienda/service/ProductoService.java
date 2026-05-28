package com.tienda.service;

import com.tienda.entity.Producto;
import com.tienda.repository.ProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepositorio repositorio;

    public List<Producto> obtenerTodos() {
        return repositorio.findAll();
    }

    public Optional<Producto> obtenerPorSku(String sku) {
        return repositorio.findById(sku);
    }

    public Producto guardar(Producto producto) {
        return repositorio.save(producto);
    }

    public void eliminar(String sku) {
        repositorio.deleteById(sku);
    }

    public void eliminarTodos() {
        repositorio.deleteAll();
    }

    public List<Producto> buscarPorNombre(String texto) {
        return repositorio.findByNombreContaining(texto);
    }

    public List<Producto> buscarPorRangoDePrecio(BigDecimal min, BigDecimal max) {
        return repositorio.findByPrecioBetween(min, max);
    }

    public List<Producto> buscarPorCategoria(String nombreCategoria) {
        return repositorio.findByCategoriaNombre(nombreCategoria);
    }

}