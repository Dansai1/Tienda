package com.tienda.backend.service;

import com.tienda.backend.entity.Categoria;
import com.tienda.backend.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository){
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listarTodos(){
        return categoriaRepository.findByActivaTrue();
    }

    public Categoria buscarPorID(Long id){
        return categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
    }

    public Categoria guardar(Categoria categoria){
        return categoriaRepository.save(categoria);
    }

    public Categoria actualizar(Long id, Categoria categoriaActualizado){
        Categoria categoria = buscarPorID(id);

        categoria.setNombre(categoriaActualizado.getNombre());
        categoria.setDescripcion(categoriaActualizado.getDescripcion());

        return categoriaRepository.save(categoria);
    }

    public Categoria activar(Long id){
        Categoria categoria = buscarPorID(id);

        categoria.setActiva(true);

        return categoriaRepository.save(categoria);
    }

    public void eliminar (Long id){
        Categoria categoria = buscarPorID(id);

        categoria.setActiva(false);

        categoriaRepository.save(categoria);
    }

}
