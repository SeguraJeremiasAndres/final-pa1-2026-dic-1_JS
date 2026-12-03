package vehiculo.exception;

public abstract class VehiculoInvalidoException extends RuntimeException {
    public VehiculoInvalidoException(String message) {
        super(message);
    }
}
