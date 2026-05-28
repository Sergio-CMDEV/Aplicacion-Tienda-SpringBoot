package com.tienda.repository;

import com.tienda.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface CategoriaRepositorio extends JpaRepository<Categoria, UUID> {

    // And - activas por nombre
    List<Categoria> findByActivaAndNombreContaining(boolean activa, String texto);

    // StartingWith - por nombre
    List<Categoria> findByNombreStartingWith(String prefijo);

    // Containing - por nombre
    List<Categoria> findByNombreContaining(String texto);

}