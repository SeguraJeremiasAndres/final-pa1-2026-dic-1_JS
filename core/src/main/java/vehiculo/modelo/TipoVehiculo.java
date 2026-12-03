package vehiculo.modelo;

public enum TipoVehiculo {
    AUTO(30000),
    CAMIONETA(55000),
    UTILITARIO(45000);

    private final double tarifaDiariaMinima;

    TipoVehiculo(double tarifaDiariaMinima) {
        this.tarifaDiariaMinima = tarifaDiariaMinima;
    }

    public double getTarifaDiariaMinima() {
        return tarifaDiariaMinima;
    }
}