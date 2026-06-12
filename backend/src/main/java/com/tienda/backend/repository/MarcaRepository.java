package com.tienda.backend.repository;


import com.tienda.backend.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MarcaRepository extends JpaRepository<Marca, Long> {
}
