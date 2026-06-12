package com.tienda.backend.repository;

import com.tienda.backend.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository <Usuario, Long>{

}
