package com.tienda.backend.controller;


import com.tienda.backend.entity.Marca;
import com.tienda.backend.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marca")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService){
        this.marcaService = marcaService;
    }

    @GetMapping
    public List<Marca> listarTodos(){
        return marcaService.listarTodos();
    }

    @GetMapping("/{id}")
    public Marca buscarPorId(@PathVariable Long id){
        return marcaService.buscarPorID(id);
    }

    @PostMapping
    public Marca guardar(@RequestBody Marca marca){
        return marcaService.guardar(marca);
    }

    @PutMapping("/{id}")
    public Marca actualizar(@PathVariable Long id, @RequestBody Marca marca){
        return marcaService.actualizar(id, marca);
    }

    @PutMapping("/{id}/activar")
    public Marca activar(@PathVariable Long id){
        return marcaService.activar(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        marcaService.eliminar(id);
    }
}
