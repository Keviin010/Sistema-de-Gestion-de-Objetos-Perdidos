package com.objetos.perdidos.model;

import com.objetos.perdidos.exception.ReglaNegocioException;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;

@Entity
@Table(name = "reclamos")
public class Reclamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Objeto objeto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Persona persona;

    @Column(nullable = false)
    private LocalDate fechaReclamo;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private EstadoReclamo estado = EstadoReclamo.PENDIENTE;

    private LocalDate fechaResolucion;

    protected Reclamo() {
    }

    public Reclamo(Objeto objeto, Persona persona) {
        this.objeto = objeto;
        this.persona = persona;
        this.fechaReclamo = LocalDate.now();
    }

    public void verificar() {
        resolver(EstadoReclamo.VERIFICADO);
    }

    public void rechazar() {
        resolver(EstadoReclamo.RECHAZADO);
    }

    private void resolver(EstadoReclamo resultado) {
        if (estado != EstadoReclamo.PENDIENTE) {
            throw new ReglaNegocioException("El reclamo ya fue resuelto");
        }
        estado = resultado;
        fechaResolucion = LocalDate.now();
    }

    public Long getId() { return id; }
    public Objeto getObjeto() { return objeto; }
    public Persona getPersona() { return persona; }
    public LocalDate getFechaReclamo() { return fechaReclamo; }
    public EstadoReclamo getEstado() { return estado; }
    public LocalDate getFechaResolucion() { return fechaResolucion; }
}
