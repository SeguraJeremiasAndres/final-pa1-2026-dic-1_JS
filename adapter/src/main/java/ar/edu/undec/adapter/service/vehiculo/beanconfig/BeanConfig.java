package ar.edu.undec.adapter.service.vehiculo.beanconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.output.ListarVehiculosRepository;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.usecase.BuscarVehiculoPorPatenteUseCase;
import vehiculo.usecase.ListarVehiculosUseCase;
import vehiculo.usecase.RegistrarVehiculoUseCase;

@Configuration
public class BeanConfig {

    @Bean
    public RegistrarVehiculoInput registrarVehiculoInput(
            RegistrarVehiculoRepository registrarVehiculoRepository
    ) {
        return new RegistrarVehiculoUseCase(registrarVehiculoRepository);
    }

    @Bean
    public ListarVehiculosInput listarVehiculosInput(
            ListarVehiculosRepository listarVehiculosRepository
    ) {
        return new ListarVehiculosUseCase(listarVehiculosRepository);
    }

    @Bean
    public BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput(
            BuscarVehiculoPorPatenteRepository buscarVehiculoPorPatenteRepository
    ) {
        return new BuscarVehiculoPorPatenteUseCase(buscarVehiculoPorPatenteRepository);
    }
}
