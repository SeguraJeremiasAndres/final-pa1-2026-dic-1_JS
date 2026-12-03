package vehiculo.usecase;

import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;

public class RegistrarVehiculoUseCase implements RegistrarVehiculoInput {

    private final RegistrarVehiculoRepository registrarVehiculoRepository;

    public RegistrarVehiculoUseCase(RegistrarVehiculoRepository registrarVehiculoRepository) {
        this.registrarVehiculoRepository = registrarVehiculoRepository;
    }

    @Override
    public Vehiculo registrar(Vehiculo vehiculo) {
        throw new UnsupportedOperationException("pendiente de implementar");
    }
}