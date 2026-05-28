package com.tienda.repositorio;

import com.tienda.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.UUID;

public interface CategoriaRepositorio extends JpaRepository<Categoria, UUID> {

    @Query("SELECT c FROM Categoria c WHERE c.activa = :activa AND c.nombre LIKE %:texto%")
    List<Categoria> buscarActivasPorNombre(@Param("activa") boolean activa, @Param("texto") String texto);

    @Query("SELECT c FROM Categoria c WHERE c.nombre LIKE :prefijo%")
    List<Categoria> buscarPorNombreQueEmpieza(@Param("prefijo") String prefijo);

    @Query("SELECT c FROM Categoria c WHERE c.nombre LIKE %:texto%")
    List<Categoria> buscarPorNombre(@Param("texto") String texto);

}