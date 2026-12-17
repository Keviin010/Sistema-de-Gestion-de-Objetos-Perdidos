package com.objetos.perdidos.model;

import com.objetos.perdidos.exception.ReglaNegocioException;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "objetos")
public class Objeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Ubicacion ubicacion;

    @Column(nullable = false)
    private LocalDate fechaEncontrado;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private EstadoObjeto estado = EstadoObjeto.ENCONTRADO;

    /** Evita que dos entregas simultáneas del mismo objeto tengan éxito. */
    @Version
    private long version;

    protected Objeto() {
    }

    public Objeto(String descripcion, Categoria categoria, Ubicacion ubicacion, LocalDate fechaEncontrado) {
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.ubicacion = ubicacion;
        this.fechaEncontrado = fechaEncontrado;
    }

    public void ponerEnCustodia() {
        if (estado != EstadoObjeto.ENCONTRADO) {
            throw new ReglaNegocioException("Solo un objeto ENCONTRADO puede pasar a custodia");
        }
        estado = EstadoObjeto.EN_CUSTODIA;
    }

    public void entregar() {
        if (estado != EstadoObjeto.EN_CUSTODIA) {
            throw new ReglaNegocioException("Solo se puede entregar un objeto EN_CUSTODIA");
        }
        estado = EstadoObjeto.RECLAMADO;
    }

    public Long getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public Categoria getCategoria() { return categoria; }
    public Ubicacion getUbicacion() { return ubicacion; }
    public LocalDate getFechaEncontrado() { return fechaEncontrado; }
    public EstadoObjeto getEstado() { return estado; }
}
