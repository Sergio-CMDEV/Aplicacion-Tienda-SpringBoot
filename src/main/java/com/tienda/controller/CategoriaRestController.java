package com.tienda.controller;

import com.tienda.entity.Categoria;
import com.tienda.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaRestController {

    @Autowired
    private CategoriaService categoriaServicio;

    //Listado general
    @GetMapping
    public List<Categoria> obtenerTodas() {
        return categoriaServicio.obtenerTodas();
    }

    //obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable UUID id) {
        return categoriaServicio.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Crear
    @PostMapping
    public ResponseEntity<Categoria> crear(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaServicio.guardar(categoria));
    }

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable UUID id, @RequestBody Categoria categoria) {
        return categoriaServicio.obtenerPorId(id).map(c -> {
            categoria.setId(id);
            return ResponseEntity.ok(categoriaServicio.guardar(categoria));
        }).orElse(ResponseEntity.notFound().build());
    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        categoriaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    //Buscar por nombre
    @GetMapping("/buscar")
    public List<Categoria> buscarPorNombre(@RequestParam String texto) {
        return categoriaServicio.buscarPorNombre(texto);
    }

    //Buscar activas por nombre
    @GetMapping("/activas")
    public List<Categoria> buscarActivas(@RequestParam String texto) {
        return categoriaServicio.buscarActivasPorNombre(true, texto);
    }

}