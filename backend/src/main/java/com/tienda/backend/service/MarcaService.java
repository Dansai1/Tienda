package com.tienda.backend.service;

import com.tienda.backend.entity.Marca;
import com.tienda.backend.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarcaService {
    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository){
        this.marcaRepository = marcaRepository;
    }

    public List<Marca> listarTodos(){
        return marcaRepository.findByActivaTrue();
    }

    public Marca buscarPorID(Long id){
        return marcaRepository.findById(id).orElseThrow(() -> new RuntimeException("Marca no encontrada"));
    }

    public  Marca guardar(Marca marca){
        return marcaRepository.save(marca);
    }

    public Marca actualizar(Long id, Marca marcaActualizada){
        Marca marca = buscarPorID(id);

        marca.setNombre(marcaActualizada.getNombre());

        return marcaRepository.save(marca);
    }

    public Marca activar(Long id){
        Marca marca = buscarPorID(id);

        marca.setActiva(true);
        return marcaRepository.save(marca);
    }

    public void eliminar(Long id){
        Marca marca = buscarPorID(id);
        marca.setActiva(false);
        marcaRepository.save(marca);
    }

}
