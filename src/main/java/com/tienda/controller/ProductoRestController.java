package com.tienda.controller;

import com.tienda.entity.Producto;
import com.tienda.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Productos", description = "Gestión de productos de la tienda")
@RestController
@RequestMapping("/api/productos")
public class ProductoRestController {

    @Autowired
    private ProductoService productoServicio;

    @Operation(summary = "Obtener todos los productos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de productos obtenida correctamente")
    })
    @GetMapping
    public List<Producto> obtenerTodos() {
        return productoServicio.obtenerTodos();
    }

    @Operation(summary = "Obtener producto por SKU")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{sku}")
    public ResponseEntity<Producto> obtenerPorSku(@PathVariable String sku) {
        return productoServicio.obtenerPorSku(sku)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto creado correctamente")
    })
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        return ResponseEntity.ok(productoServicio.guardar(producto));
    }

    @Operation(summary = "Actualizar un producto existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PutMapping("/{sku}")
    public ResponseEntity<Producto> actualizar(@PathVariable String sku, @RequestBody Producto producto) {
        return productoServicio.obtenerPorSku(sku).map(p -> {
            producto.setSku(sku);
            return ResponseEntity.ok(productoServicio.guardar(producto));
        }).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un producto")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado correctamente")
    })
    @DeleteMapping("/{sku}")
    public ResponseEntity<Void> eliminar(@PathVariable String sku) {
        productoServicio.eliminar(sku);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar productos por nombre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Resultados de búsqueda obtenidos")
    })
    @GetMapping("/buscar")
    public List<Producto> buscarPorNombre(@RequestParam String texto) {
        return productoServicio.buscarPorNombre(texto);
    }

    @Operation(summary = "Buscar productos por rango de precio")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Productos filtrados por precio")
    })
    @GetMapping("/precio")
    public List<Producto> buscarPorPrecio(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return productoServicio.buscarPorRangoDePrecio(min, max);
    }

    @Operation(summary = "Buscar productos por categoría")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Productos de la categoría obtenidos")
    })
    @GetMapping("/categoria/{nombre}")
    public List<Producto> buscarPorCategoria(@PathVariable String nombre) {
        return productoServicio.buscarPorCategoria(nombre);
    }
}