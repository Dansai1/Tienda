package com.tienda.backend.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    private String descripcion;
    private boolean activa;

    @OneToMany(mappedBy = "categoria")
    private List<Producto> productos;
}
