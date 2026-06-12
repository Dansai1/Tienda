package com.tienda.backend.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nombre;
    private boolean activa;

    @OneToMany(mappedBy = "marca")
    private List<Producto> productos;
}
