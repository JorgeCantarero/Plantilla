package com.smartstep;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.smartstep.Plantilla.model.*;

@ExtendWith(MockitoExtension.class)
public class MedicionServiceTest {
    
    @Mock
    private RepositoryMedicion repositoryMedicion;

    @Mock
    private RepositorySensor repositorySensor;

    @InjectMocks
    private MedicionService medicionService;

    @Test
    @DisplayName("Comprueba que la medición se guarda correctamente")
    public void guardarMedicion_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.saveAndFlush(medicion)).thenReturn(medicion);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(false);

        // Act
        medicionService.guardarMedicion(medicion);

        // Assert
        verify(repositoryMedicion).saveAndFlush(medicion);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al guardar una medición con un ID existente")
    public void guardarMedicion_IDExistente() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            medicionService.guardarMedicion(medicion);
        });

        // Assert
        assertTrue(exception.getMessage().contains("Ya existe una medición con ese ID"));
    }

    @Test
    @DisplayName("obtener medición por id")
    public void obtenerMedicionPorId_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.findById(medicion.getId())).thenReturn(java.util.Optional.of(medicion));

        // Act
        Medicion medicion_obtenida = medicionService.obtenerMedicionPorId(medicion.getId());

        // Assert
        assertEquals(medicion, medicion_obtenida);
    }

    @Test
    @DisplayName("eliminar Medicion por id")
    public void eliminarMedicionPorId_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);

        // Act
        medicionService.eliminarMedicion(medicion.getId());

        // Assert
        verify(repositoryMedicion).deleteById(medicion.getId());
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al eliminar una medición que no existe")
    public void eliminarMedicion_IDNoExistente() {
        // Arrange
        int id = 1;
        when(repositoryMedicion.existsById(id)).thenReturn(false);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            medicionService.eliminarMedicion(id);
        });

        // Assert
        assertTrue(exception.getMessage().contains("No se encontró la medición"));
    }

    @Test
    @DisplayName("eliminar Medicion por medicion")
    public void eliminarMedicionPorMedicion_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);

        // Act
        medicionService.eliminarMedicion(medicion);

        // Assert
        verify(repositoryMedicion).delete(medicion);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al eliminar una medición que no existe")
    public void eliminarMedicion_MedicionNoExistente() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(false);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            medicionService.eliminarMedicion(medicion);
        });

        // Assert
        assertTrue(exception.getMessage().contains("No se encontró la medición"));
    }

    @Test
    @DisplayName("actualizar medición correctamente")
    public void actualizarMedicion_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);
        when(repositoryMedicion.findById(medicion.getId())).thenReturn(java.util.Optional.of(medicion));
        when(repositorySensor.findById(sensor.getId())).thenReturn(java.util.Optional.of(sensor));

        // Act
        medicionService.actualizarMedicion(medicion);

        // Assert
        verify(repositoryMedicion).saveAndFlush(medicion);
    }

    @Test
    @DisplayName("actualizar medición sin sensor")
    public void actualizarMedicion_SensorNulo() {
        // Arrange
        Medicion existente = new Medicion(1, 20.0, "2022-12-31", new Sensor(1, List.of("10.12345", "-20.54321")));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", null);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);
        when(repositoryMedicion.findById(medicion.getId())).thenReturn(java.util.Optional.of(existente));

        // Act
        medicionService.actualizarMedicion(medicion);

        // Assert
        assertNull(existente.getSensor());
        assertEquals(25.0, existente.getPresion());
        assertEquals("2023-01-01", existente.getFecha());
        verify(repositorySensor, never()).findById(anyInt());
        verify(repositoryMedicion).saveAndFlush(existente);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al actualizar una medición que no existe")
    public void actualizarMedicion_MedicionNoExistente() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            medicionService.actualizarMedicion(medicion);
        });
        assertTrue(exception.getMessage().contains("No se encontró la medición"));
    }

    @Test
    @DisplayName("actualizar medición lanza 404 si findById no encuentra la medición")
    public void actualizarMedicion_FindByIdSinResultado() {
        // Arrange
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", null);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);
        when(repositoryMedicion.findById(medicion.getId())).thenReturn(java.util.Optional.empty());

        // Act
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> medicionService.actualizarMedicion(medicion));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertEquals("No se encontró la medición", exception.getReason());
    }

    @Test
    @DisplayName("actualizar medición lanza 404 si no encuentra el sensor")
    public void actualizarMedicion_SensorFindByIdSinResultado() {
        // Arrange
        Sensor sensorSolicitado = new Sensor(2, List.of("10.12345", "-20.54321"));
        Medicion medicionExistente = new Medicion(1, 20.0, "2022-12-31",
                new Sensor(1, List.of("10.12345", "-20.54321")));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensorSolicitado);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);
        when(repositoryMedicion.findById(medicion.getId()))
                .thenReturn(java.util.Optional.of(medicionExistente));
        when(repositorySensor.findById(sensorSolicitado.getId())).thenReturn(java.util.Optional.empty());

        // Act
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> medicionService.actualizarMedicion(medicion));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertEquals("No se encontró el sensor", exception.getReason());
    }

    @Test
    @DisplayName("obtener todos las mediciones")
    public void obtenerTodasLasMediciones_Correcto() {
        // Arrange
        Sensor sensor1 = new Sensor(1, List.of("10.12345", "-20.54321"));
        Sensor sensor2 = new Sensor(2, List.of("15.67890", "-25.43210"));
        Medicion medicion1 = new Medicion(1, 25.0, "2023-01-01", sensor1);
        Medicion medicion2 = new Medicion(2, 30.0, "2023-01-02", sensor2);
        when(repositoryMedicion.findAll()).thenReturn(List.of(medicion1, medicion2));

        // Act
        List<Medicion> mediciones_obtenidas = medicionService.obtenerTodasLasMediciones();

        // Assert
        assertEquals(2, mediciones_obtenidas.size());
        assertTrue(mediciones_obtenidas.contains(medicion1));
        assertTrue(mediciones_obtenidas.contains(medicion2));
    }

    @Test
    @DisplayName("Se crea una medicion para un sensor especifico")
    public void crearMedicionParaSensor_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", sensor);
        when(repositorySensor.findById(sensor.getId())).thenReturn(java.util.Optional.of(sensor));
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(false);
        when(repositoryMedicion.saveAndFlush(medicion)).thenReturn(medicion);

        // Act
        Medicion medicion_creada = medicionService.crearMedicionParaSensor(sensor.getId(), medicion);

        // Assert
        assertEquals(medicion, medicion_creada);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al crear una medición para un sensor especifico con un ID existente")
    public void crearMedicionParaSensor_IdExistente() {
        // Arrange
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", null);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(true);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            medicionService.crearMedicionParaSensor(1, medicion);
        });

        // Assert
        assertTrue(exception.getMessage().contains("Ya existe una medición con ese ID"));
    }

    @Test
    @DisplayName("crear medición lanza 404 si no encuentra el sensor")
    public void crearMedicionParaSensor_SensorFindByIdSinResultado() {
        // Arrange
        Medicion medicion = new Medicion(1, 25.0, "2023-01-01", null);
        when(repositoryMedicion.existsById(medicion.getId())).thenReturn(false);
        when(repositorySensor.findById(1)).thenReturn(java.util.Optional.empty());

        // Act
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> medicionService.crearMedicionParaSensor(1, medicion));

        // Assert
        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        assertEquals("No se encontró el sensor", exception.getReason());
    }
}