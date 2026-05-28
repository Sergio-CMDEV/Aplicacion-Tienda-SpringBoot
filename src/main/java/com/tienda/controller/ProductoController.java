package com.tienda.controller;

import com.tienda.entity.Producto;
import com.tienda.service.CategoriaService;
import com.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoServicio;

    @Autowired
    private CategoriaService categoriaServicio;

    // Listado general
    @GetMapping
    public String listar(Model modelo) {
        modelo.addAttribute("productos", productoServicio.obtenerTodos());
        return "productos/lista";
    }

    // Formulario nuevo producto
    @GetMapping("/nuevo")
    public String formularioNuevo(Model modelo) {
        modelo.addAttribute("producto", new Producto());
        modelo.addAttribute("categorias", categoriaServicio.obtenerTodas());
        return "productos/formulario";
    }

    // Guardar nuevo producto
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        productoServicio.guardar(producto);
        return "redirect:/productos";
    }

    // Formulario editar
    @GetMapping("/editar/{sku}")
    public String formularioEditar(@PathVariable String sku, Model modelo) {
        productoServicio.obtenerPorSku(sku).ifPresent(p -> modelo.addAttribute("producto", p));
        modelo.addAttribute("categorias", categoriaServicio.obtenerTodas());
        return "productos/formulario";
    }

    // Eliminar
    @GetMapping("/eliminar/{sku}")
    public String eliminar(@PathVariable String sku) {
        productoServicio.eliminar(sku);
        return "redirect:/productos";
    }

    // Confirmación borrar
    @GetMapping("/borrar-todo")
    public String confirmarBorrarTodo(Model modelo) {
        modelo.addAttribute("total", productoServicio.obtenerTodos().size());
        return "productos/confirmar-borrar";
    }

    // Ejecutar borrar
    @PostMapping("/borrar-todo")
    public String borrarTodo() {
        productoServicio.eliminarTodos();
        return "redirect:/productos";
    }

    // Listado filtrado por nombre
    @GetMapping("/buscar")
    public String buscar(@RequestParam String texto, Model modelo) {
        modelo.addAttribute("productos", productoServicio.buscarPorNombre(texto));
        modelo.addAttribute("texto", texto);
        return "productos/lista";
    }
}