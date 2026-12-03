package vehiculo.modelo;

import vehiculo.exception.CampoObligatorioException;
import vehiculo.exception.FechaIngresoInvalidaException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.TarifaDiariaInvalidaException;

import java.time.LocalDate;
import java.util.UUID;
import java.util.regex.Pattern;

public class Vehiculo {

    private static final Pattern FORMATO_PATENTE = Pattern.compile("[A-Z]{2}[0-9]{3}[A-Z]{2}");

    private final UUID id;
    private final String patente;
    private final String marca;
    private final LocalDate fechaIngreso;
    private final TipoVehiculo tipo;
    private final double tarifaDiaria;

    private Vehiculo(UUID id, String patente, String marca, LocalDate fechaIngreso,
                     TipoVehiculo tipo, double tarifaDiaria) {
        this.id = id;
        this.patente = patente;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.tipo = tipo;
        this.tarifaDiaria = tarifaDiaria;
    }

    public static Vehiculo factory(String patente, String marca, LocalDate fechaIngreso,
                                   TipoVehiculo tipo, double tarifaDiaria) {
        return reconstruir(UUID.randomUUID(), patente, marca, fechaIngreso, tipo, tarifaDiaria);
    }

    public static Vehiculo reconstruir(UUID id, String patente, String marca, LocalDate fechaIngreso,
                                       TipoVehiculo tipo, double tarifaDiaria) {
        validarObligatorio(id, "id");
        validarPatente(patente);
        validarObligatorio(marca, "marca");
        validarObligatorio(fechaIngreso, "fechaIngreso");
        validarObligatorio(tipo, "tipo");
        validarFechaIngreso(fechaIngreso);
        validarTarifaDiaria(tarifaDiaria, tipo);

        return new Vehiculo(id, patente, marca, fechaIngreso, tipo, tarifaDiaria);
    }

    private static void validarObligatorio(Object valor, String campo) {
        if (valor == null) {
            throw new CampoObligatorioException("El campo " + campo + " es obligatorio");
        }
    }

    private static void validarObligatorio(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new CampoObligatorioException("El campo " + campo + " es obligatorio");
        }
    }

    private static void validarFechaIngreso(LocalDate fechaIngreso) {
        if (fechaIngreso.isAfter(LocalDate.now())) {
            throw new FechaIngresoInvalidaException("El campo fechaIngreso no puede ser posterior a hoy");
        }
    }

    private static void validarTarifaDiaria(double tarifaDiaria, TipoVehiculo tipo) {
        if (!(tarifaDiaria > 0)) {
            throw new TarifaDiariaInvalidaException("El campo tarifaDiaria debe ser mayor a cero");
        }
        if (tarifaDiaria < tipo.getTarifaDiariaMinima()) {
            throw new TarifaDiariaInvalidaException(
                    "El campo tarifaDiaria no alcanza el minimo para el tipo " + tipo
            );
        }
    }

    private static void validarPatente(String patente) {
        if (patente == null) {
            throw new PatenteNulaException("la patente no puede ser nula");
        }
        if (patente.isBlank()) {
            throw new CampoObligatorioException("El campo patente es obligatorio");
        }
        if (!FORMATO_PATENTE.matcher(patente).matches()) {
            throw new PatenteFormatoInvalidoException("el formato de la patente es inválido");
        }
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