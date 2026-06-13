package com.tienda.backend.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tienda.backend.enums.RolUsuario;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    private String email;
    private String password;
    private boolean activo;

    @Enumerated(EnumType.STRING)
    private RolUsuario rol;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<Orden> ordenes;

}