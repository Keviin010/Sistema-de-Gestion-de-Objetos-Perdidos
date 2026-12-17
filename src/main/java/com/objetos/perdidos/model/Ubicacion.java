package com.objetos.perdidos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ubicaciones")
public class Ubicacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String tipoLugar;

    protected Ubicacion() {
    }

    public Ubicacion(String nombre, String tipoLugar) {
        this.nombre = nombre;
        this.tipoLugar = tipoLugar;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoLugar() { return tipoLugar; }
}
