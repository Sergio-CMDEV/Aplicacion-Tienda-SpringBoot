package com.tienda.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Schema(description = "Producto de la tienda")
@Entity
@Table(name = "productos")
public class Producto {

    @Schema(description = "Código único del producto", example = "ELEC-001")
    @Id
    @Column(nullable = false, unique = true)
    private String sku;

    @Schema(description = "Nombre del producto", example = "Auriculares Bluetooth")
    @Column(nullable = false)
    private String nombre;

    @Schema(description = "Precio del producto", example = "49.99")
    @Column(nullable = false)
    private BigDecimal precio;

    @Schema(description = "Unidades disponibles", example = "30")
    private int stock;

    @Schema(description = "URL de la imagen del producto", example = "https://i.imgur.com/auriculares.jpg")
    private String imagen;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    //Constructor vacío
    public Producto() {}

    //Constructor con campos
    public Producto(String sku, String nombre, BigDecimal precio, int stock, String imagen, Categoria categoria) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.imagen = imagen;
        this.categoria = categoria;
    }

    //Getters y Setters
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}