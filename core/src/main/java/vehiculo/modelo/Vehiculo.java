package vehiculo.modelo;

import java.time.LocalDate;
import java.util.UUID;

public class Vehiculo {

    private Vehiculo() {
    }

    public static Vehiculo factory(String patente, String marca, LocalDate fechaIngreso,
                                   TipoVehiculo tipo, double tarifaDiaria) {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public UUID getId() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public String getPatente() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public String getMarca() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public LocalDate getFechaIngreso() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public TipoVehiculo getTipo() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }

    public double getTarifaDiaria() {
        throw new UnsupportedOperationException("pendiente de implementar");
    }
}