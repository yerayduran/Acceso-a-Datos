package com.concesionario.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Coche")
public class Coche {

    @Id
    @Column(length = 7, nullable = false)
    private String matricula;

    @Column(length = 100, nullable = false)
    private String marca;

    @Column(length = 100, nullable = false)
    private String modelo;

    @Column(name = "precio_base", precision = 10, scale = 2, nullable = false)
    private BigDecimal precioBase;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "concesionario_id", nullable = false)
    private Concesionario concesionario;



}
