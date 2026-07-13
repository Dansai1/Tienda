package com.tienda.backend.service;

import com.tienda.backend.entity.Categoria;
import com.tienda.backend.entity.Marca;
import com.tienda.backend.entity.Producto;
import com.tienda.backend.repository.CategoriaRepository;
import com.tienda.backend.repository.MarcaRepository;
import com.tienda.backend.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, MarcaRepository marcaRepository){
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
    }

    public List<Producto> listarActivos() {
        return productoRepository.findByActivoTrue();
    }
    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id){
        return productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto){
        Categoria categoria = categoriaRepository
                .findById(producto.getCategoria().getId())
                .orElseThrow(() ->
                        new RuntimeException("Categoria no encontrada"));

        Marca marca = marcaRepository
                .findById(producto.getMarca().getId())
                .orElseThrow(() ->
                        new RuntimeException("Marca no encontrada"));

        producto.setCategoria(categoria);
        producto.setMarca(marca);

        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto productoActualizado){
        Producto producto = buscarPorId(id);

        Categoria categoria = categoriaRepository
                .findById(productoActualizado.getCategoria().getId())
                .orElseThrow(() ->
                        new RuntimeException("Categoria no encontrada"));

        Marca marca = marcaRepository
                .findById(productoActualizado.getMarca().getId())
                .orElseThrow(() ->
                        new RuntimeException("Marca no encontrada"));

        producto.setNombre(productoActualizado.getNombre());
        producto.setDescripcion(productoActualizado.getDescripcion());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setImagenURL(productoActualizado.getImagenURL());
        producto.setStock(productoActualizado.getStock());
        producto.setCategoria(categoria);
        producto.setMarca(marca);

        return productoRepository.save(producto);
    }

    public Producto activar(Long id){
        Producto producto = buscarPorId(id);

        producto.setActivo(true);
        return productoRepository.save(producto);
    }

    public void eliminar(Long id){
        Producto producto = buscarPorId(id);

        producto.setActivo(false);

        productoRepository.save(producto);
    }
}
