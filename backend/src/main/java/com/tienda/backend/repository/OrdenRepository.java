package com.tienda.backend.repository;

import com.tienda.backend.entity.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrdenRepository extends JpaRepository<Orden, Long>{

}
