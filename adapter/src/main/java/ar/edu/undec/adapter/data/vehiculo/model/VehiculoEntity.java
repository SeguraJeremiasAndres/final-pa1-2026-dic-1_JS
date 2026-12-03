package ar.edu.undec.adapter.data.vehiculo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import vehiculo.modelo.TipoVehiculo;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "vehiculos")
public class VehiculoEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String patente;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private LocalDate fechaIngreso;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoVehiculo tipo;

    @Column(nullable = false)
    private double tarifaDiaria;

    protected VehiculoEntity() {
    }

    public VehiculoEntity(UUID id, String patente, String marca, LocalDate fechaIngreso,
                          TipoVehiculo tipo, double tarifaDiaria) {
        this.id = id;
        this.patente = patente;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.tipo = tipo;
        this.tarifaDiaria = tarifaDiaria;
    }

    public UUID getId() {
        return id;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public TipoVehiculo getTipo() {
        return tipo;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }
}
