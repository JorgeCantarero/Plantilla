package com.smartstep;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.smartstep.Plantilla.model.*;
public class SensorTest {
    private Sensor sensor;

    @BeforeEach
    public void setUp() {
        sensor = new Sensor();
    }

    @Test
    @DisplayName("Comprueba que el sensor se crea correctamente")
    public void sensor_Constructor_Correcto() {
        // Arrange
        int id = 1;
        sensor.setId(id);
        List<String> coordenadas = new ArrayList<String>();
        coordenadas.add("10.12345");
        coordenadas.add("-20.54321");

        sensor.setCoordenadas(coordenadas);

        // Act
        int id_obtained = sensor.getId();
        List<String> coordenadas_obtained = sensor.getCoordenadas();

        // Assert
        assertEquals(id, id_obtained);
        assertEquals(coordenadas, coordenadas_obtained);
    }

    @Test
    @DisplayName("Comprueba que el sensor se crea correctamente con el constructor vacío")
    public void sensor_Constructor_Vacio() {
        // Arrange

        // Act
        Sensor sensor_vacio = new Sensor();

        // Assert
        assertEquals(0, sensor_vacio.getId());
        assertEquals(null, sensor_vacio.getCoordenadas());
    }

    @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        int id = 1;
        sensor.setId(id);

        // Act
        int id_obtained = sensor.getId();

        // Assert
        assertEquals(id, id_obtained);   
    }

    @Test
    @DisplayName("Comprueba que las coordenadas se obtienen correctamente")
    public void coordenadas_getCoordenadas_Correcto() {
        // Arrange
        List<String> coordenadas = new ArrayList<String>();
        coordenadas.add("10.12345");
        coordenadas.add("-20.54321");

        sensor.setCoordenadas(coordenadas);

        // Act
        List<String> coordenadas_obtained = sensor.getCoordenadas();

        // Assert
        assertEquals(coordenadas, coordenadas_obtained);
    }
}