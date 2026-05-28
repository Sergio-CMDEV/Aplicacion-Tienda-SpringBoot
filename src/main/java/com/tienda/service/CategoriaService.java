package com.tienda.service;

import com.tienda.entity.Categoria;
import com.tienda.repository.CategoriaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepositorio repositorio;

    public List<Categoria> obtenerTodas() {
        return repositorio.findAll();
    }

    public Optional<Categoria> obtenerPorId(UUID id) {
        return repositorio.findById(id);
    }

    public Categoria guardar(Categoria categoria) {
        return repositorio.save(categoria);
    }

    public void eliminar(UUID id) {
        repositorio.deleteById(id);
    }

    public void eliminarTodas() {
        repositorio.deleteAll();
    }

    public List<Categoria> buscarPorNombre(String texto) {
        return repositorio.findByNombreContaining(texto);
    }

    public List<Categoria> buscarActivasPorNombre(boolean activa, String texto) {
        return repositorio.findByActivaAndNombreContaining(activa, texto);
    }

}