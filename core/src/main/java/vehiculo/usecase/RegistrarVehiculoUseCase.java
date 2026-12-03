package vehiculo.usecase;

import vehiculo.exception.VehiculoDuplicadoException;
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
        if (registrarVehiculoRepository.existsByPatente(vehiculo.getPatente())) {
            throw new VehiculoDuplicadoException("La patente ya se encuentra registrada");
        }

        return registrarVehiculoRepository.guardar(vehiculo);
    }
}