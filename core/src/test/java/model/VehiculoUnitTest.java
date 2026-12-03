package model;

import org.junit.jupiter.api.Test;
import vehiculo.exception.CampoObligatorioException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.VehiculoInvalidoException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class VehiculoUnitTest {

    @Test
    void factory_DeberiaCrearVehiculoCorrectamente() {
        LocalDate fechaIngreso = LocalDate.of(2025, 5, 10);

        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                fechaIngreso,
                TipoVehiculo.CAMIONETA,
                60000
        );

        assertNotNull(vehiculo);
        assertNotNull(vehiculo.getId());
        assertEquals("AB123CD", vehiculo.getPatente());
        assertEquals("Toyota", vehiculo.getMarca());
        assertEquals(fechaIngreso, vehiculo.getFechaIngreso());
        assertEquals(TipoVehiculo.CAMIONETA, vehiculo.getTipo());
        assertEquals(60000, vehiculo.getTarifaDiaria());
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteEsNula() {
        assertThrows(
                PatenteNulaException.class,
                () -> Vehiculo.factory(
                        null,
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void factory_DeberiaLanzarExcepcionCuandoPatenteTieneFormatoInvalido() {
        assertThrows(
                PatenteFormatoInvalidoException.class,
                () -> Vehiculo.factory(
                        "ABC123",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void factory_conPatenteEnBlanco_lanzaCampoObligatorioException() {
        CampoObligatorioException excepcion = assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "   ",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("patente"));
    }

    @Test
    void factory_conPatenteVacia_lanzaCampoObligatorioException() {
        assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void factory_conMarcaNula_lanzaCampoObligatorioException() {
        CampoObligatorioException excepcion = assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        null,
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("marca"));
    }

    @Test
    void factory_conMarcaEnBlanco_lanzaCampoObligatorioException() {
        CampoObligatorioException excepcion = assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "   ",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("marca"));
    }

    @Test
    void factory_conMarcaVacia_lanzaCampoObligatorioException() {
        assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );
    }

    @Test
    void factory_conFechaIngresoNula_lanzaCampoObligatorioException() {
        CampoObligatorioException excepcion = assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        null,
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("fechaIngreso"));
    }

    @Test
    void factory_conFechaIngresoPosteriorAHoy_lanzaVehiculoInvalidoException() {
        VehiculoInvalidoException excepcion = assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.now().plusDays(1),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("fechaIngreso"));
    }

    @Test
    void factory_conFechaIngresoDeHoy_creaVehiculo() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.now(),
                TipoVehiculo.CAMIONETA,
                60000
        );

        assertEquals(LocalDate.now(), vehiculo.getFechaIngreso());
    }

    @Test
    void factory_conTipoNulo_lanzaCampoObligatorioException() {
        CampoObligatorioException excepcion = assertThrows(
                CampoObligatorioException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        null,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("tipo"));
    }

    @Test
    void factory_conTarifaDiariaCero_lanzaVehiculoInvalidoException() {
        VehiculoInvalidoException excepcion = assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        0
                )
        );

        assertTrue(excepcion.getMessage().contains("tarifaDiaria"));
    }

    @Test
    void factory_conTarifaDiariaNegativa_lanzaVehiculoInvalidoException() {
        VehiculoInvalidoException excepcion = assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        -1
                )
        );

        assertTrue(excepcion.getMessage().contains("tarifaDiaria"));
    }

    @Test
    void factory_conAutoPorDebajoDeTarifaMinima_lanzaVehiculoInvalidoException() {
        assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.AUTO,
                        29999
                )
        );
    }

    @Test
    void factory_conAutoEnTarifaMinima_creaVehiculo() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.AUTO,
                30000
        );

        assertEquals(30000, vehiculo.getTarifaDiaria());
    }

    @Test
    void factory_conUtilitarioPorDebajoDeTarifaMinima_lanzaVehiculoInvalidoException() {
        assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.UTILITARIO,
                        44999
                )
        );
    }

    @Test
    void factory_conUtilitarioEnTarifaMinima_creaVehiculo() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.UTILITARIO,
                45000
        );

        assertEquals(45000, vehiculo.getTarifaDiaria());
    }

    @Test
    void factory_conCamionetaPorDebajoDeTarifaMinima_lanzaVehiculoInvalidoException() {
        assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.factory(
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        54999
                )
        );
    }

    @Test
    void factory_conCamionetaEnTarifaMinima_creaVehiculo() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                55000
        );

        assertEquals(55000, vehiculo.getTarifaDiaria());
    }

    @Test
    void reconstruir_conIdNulo_lanzaVehiculoInvalidoException() {
        VehiculoInvalidoException excepcion = assertThrows(
                VehiculoInvalidoException.class,
                () -> Vehiculo.reconstruir(
                        null,
                        "AB123CD",
                        "Toyota",
                        LocalDate.of(2025, 5, 10),
                        TipoVehiculo.CAMIONETA,
                        60000
                )
        );

        assertTrue(excepcion.getMessage().contains("id"));
    }

}
