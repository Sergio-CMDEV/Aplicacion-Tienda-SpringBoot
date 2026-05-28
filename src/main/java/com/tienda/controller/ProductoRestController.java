package com.tienda.controller;

import com.tienda.entity.Producto;
import com.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoRestController {

    @Autowired
    private ProductoService productoServicio;

    //listado general
    @GetMapping
    public List<Producto> obtenerTodos() {
        return productoServicio.obtenerTodos();
    }

    //obtener por SKU
    @GetMapping("/{sku}")
    public ResponseEntity<Producto> obtenerPorSku(@PathVariable String sku) {
        return productoServicio.obtenerPorSku(sku)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Crear
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        return ResponseEntity.ok(productoServicio.guardar(producto));
    }

    //Actualizar
    @PutMapping("/{sku}")
    public ResponseEntity<Producto> actualizar(@PathVariable String sku, @RequestBody Producto producto) {
        return productoServicio.obtenerPorSku(sku).map(p -> {
            producto.setSku(sku);
            return ResponseEntity.ok(productoServicio.guardar(producto));
        }).orElse(ResponseEntity.notFound().build());
    }

    //Eliminar
    @DeleteMapping("/{sku}")
    public ResponseEntity<Void> eliminar(@PathVariable String sku) {
        productoServicio.eliminar(sku);
        return ResponseEntity.noContent().build();
    }

    //Buscar por nombre
    @GetMapping("/buscar")
    public List<Producto> buscarPorNombre(@RequestParam String texto) {
        return productoServicio.buscarPorNombre(texto);
    }

    //Buscar por rango de precio
    @GetMapping("/precio")
    public List<Producto> buscarPorPrecio(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return productoServicio.buscarPorRangoDePrecio(min, max);
    }

    //Buscar por categoria
    @GetMapping("/categoria/{nombre}")
    public List<Producto> buscarPorCategoria(@PathVariable String nombre) {
        return productoServicio.buscarPorCategoria(nombre);
    }
}