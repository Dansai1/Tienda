package com.tienda.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tienda.backend.enums.EstadoOrden;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Orden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDateTime fecha;
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private EstadoOrden estado;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(mappedBy = "orden")
    @JsonIgnore
    private List<DetalleOrden> detalleOrdenes;
}
