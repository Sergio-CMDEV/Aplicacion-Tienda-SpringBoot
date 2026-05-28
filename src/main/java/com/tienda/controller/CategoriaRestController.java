package com.tienda.controller;

import com.tienda.entity.Categoria;
import com.tienda.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@Tag(name = "Categorias", description = "Gestión de categorías de la tienda")
@RestController
@RequestMapping("/api/categorias")
public class CategoriaRestController {

    @Autowired
    private CategoriaService categoriaServicio;

    //Listado general
    @Operation(summary = "Obtener todas las categorías")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de categorías obtenida correctamente")
    })
    @GetMapping
    public List<Categoria> obtenerTodas() {
        return categoriaServicio.obtenerTodas();
    }

    //obtener por ID
    @Operation(summary = "Obtener categoría por ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría encontrada"),
            @ApiResponse(responseCode = "404", description = "Categoría no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable UUID id) {
        return categoriaServicio.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Crear
    @Operation(summary = "Crear una nueva categoría")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría creada correctamente")
    })
    @PostMapping
    public ResponseEntity<Categoria> crear(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaServicio.guardar(categoria));
    }

    //Actualizar
    @Operation(summary = "Actualizar una categoría existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categoría actualizada correctamente"),
            @ApiResponse(responseCode = "404", description = "Categoría no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable UUID id, @RequestBody Categoria categoria) {
        return categoriaServicio.obtenerPorId(id).map(c -> {
            categoria.setId(id);
            return ResponseEntity.ok(categoriaServicio.guardar(categoria));
        }).orElse(ResponseEntity.notFound().build());
    }

    //Eliminar
    @Operation(summary = "Eliminar una categoría")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Categoría eliminada correctamente")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        categoriaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    //Buscar por nombre
    @Operation(summary = "Buscar categorías por nombre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Resultados de búsqueda obtenidos")
    })
    @GetMapping("/buscar")
    public List<Categoria> buscarPorNombre(@RequestParam String texto) {
        return categoriaServicio.buscarPorNombre(texto);
    }

    //Buscar activas por nombre
    @Operation(summary = "Buscar categorías activas por nombre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Categorías activas obtenidas")
    })
    @GetMapping("/activas")
    public List<Categoria> buscarActivas(@RequestParam String texto) {
        return categoriaServicio.buscarActivasPorNombre(true, texto);
    }

}