package com.tienda.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.UUID;

@Schema(description = "Categoría de productos")
@Entity
@Table(name = "categorias")
public class Categoria {

    @Schema(description = "Identificador único de la categoría")
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Schema(description = "Nombre único de la categoría", example = "Electrónica")
    @Column(unique = true, nullable = false)
    private String nombre;

    @Schema(description = "Descripción de la categoría", example = "Dispositivos y gadgets electrónicos")
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Schema(description = "Indica si la categoría está activa", example = "true")
    private boolean activa;

    //Constructor vacío (obligatorio para JPA)
    public Categoria() {}

    //Constructor con campos
    public Categoria(String nombre, String descripcion, boolean activa) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.activa = activa;
    }

    //Getters y Setters
    public UUID getId() { return id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public void setId(UUID id) {
        this.id = id;
    }
}