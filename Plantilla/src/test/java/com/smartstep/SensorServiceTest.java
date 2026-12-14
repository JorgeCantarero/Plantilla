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

import com.smartstep.Plantilla.model.*;

@ExtendWith(MockitoExtension.class)
public class SensorServiceTest {
    @Mock
    private RepositorySensor repositorySensor;

    @InjectMocks
    private SensorService sensorService;

    @Test
    @DisplayName("Comprueba que el sensor se guarda correctamente")
    public void guardarSensor_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.saveAndFlush(sensor)).thenReturn(sensor);
        when(repositorySensor.existsById(sensor.getId())).thenReturn(false);

        // Act
        sensorService.guardarSensor(sensor);

        // Assert
        verify(repositorySensor).saveAndFlush(sensor);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al guardar un sensor con un ID existente")
    public void guardarSensor_IDExistente() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.existsById(sensor.getId())).thenReturn(true);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            sensorService.guardarSensor(sensor);
        });

        // Assert
        assertEquals("Ya existe un sensor con ese ID", exception.getMessage());
    }

    @Test
    @DisplayName("obtener sensor por id")
    public void obtenerSensorPorId_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.findById(sensor.getId())).thenReturn(java.util.Optional.of(sensor));

        // Act
        Sensor sensor_obtenido = sensorService.obtenerSensorPorId(sensor.getId());

        // Assert
        assertEquals(sensor, sensor_obtenido);
    }

    @Test
    @DisplayName("eliminar sensor por id")
    public void eliminarSensorPorId_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.existsById(sensor.getId())).thenReturn(true);

        // Act
        sensorService.eliminarSensor(sensor.getId());

        // Assert
        verify(repositorySensor).deleteById(sensor.getId());
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al eliminar un sensor que no existe")
    public void eliminarSensor_IDNoExistente() {
        // Arrange
        int id = 1;
        when(repositorySensor.existsById(id)).thenReturn(false);

        // Act
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            sensorService.eliminarSensor(id);
        });

        // Assert
        assertEquals("No se encontró el sensor", exception.getMessage());
    }

    @Test
    @DisplayName("actualizar sensor")
    public void actualizarSensor_Correcto() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.existsById(sensor.getId())).thenReturn(true);
        when(repositorySensor.save(sensor)).thenReturn(sensor);

        // Act
        sensorService.actualizarSensor(sensor);

        // Assert
        verify(repositorySensor).save(sensor);
    }

    @Test
    @DisplayName("Comprueba que se lanza una excepción al actualizar un sensor que no existe")
    public void actualizarSensor_IDNoExistente() {
        // Arrange
        Sensor sensor = new Sensor(1, List.of("10.12345", "-20.54321"));
        when(repositorySensor.existsById(sensor.getId())).thenReturn(false);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            sensorService.actualizarSensor(sensor);
        });
        assertEquals("No se encontró el sensor", exception.getMessage());
    }

    @Test
    @DisplayName("obtener todos los sensores")
    public void obtenerTodosLosSensores_Correcto() {
        // Arrange
        Sensor sensor1 = new Sensor(1, List.of("10.12345", "-20.54321"));
        Sensor sensor2 = new Sensor(2, List.of("15.67890", "-25.43210"));
        when(repositorySensor.findAll()).thenReturn(List.of(sensor1, sensor2));

        // Act
        List<Sensor> sensores_obtenidos = sensorService.obtenerTodosLosSensores();

        // Assert
        assertEquals(2, sensores_obtenidos.size());
        assertTrue(sensores_obtenidos.contains(sensor1));
        assertTrue(sensores_obtenidos.contains(sensor2));
    }
}