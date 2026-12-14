package com.smartstep;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.smartstep.Plantilla.model.*;

@ExtendWith(MockitoExtension.class)
public class MedicionTest {
    private Medicion medicion;
    private Sensor sensor;

    @BeforeEach
    public void setUp() {
        medicion = new Medicion();
        sensor = new Sensor();
    }

    @Test
    @DisplayName("Comprueba que la medicion se crea correctamente")
    public void medicion_Constructor_Correcto() {
        // Arrange
        int id = 1;
        medicion.setId(id);

        double presion = 120.0;
        medicion.setPresion(presion);

        String fecha = "2024-06-01";
        medicion.setFecha(fecha);

        medicion.setSensor(sensor);

        // Act
        int id_obtained = medicion.getId();
        double presion_obtained = medicion.getPresion();
        String fecha_obtained = medicion.getFecha();
        Sensor sensor_obtained = medicion.getSensor();
        // Assert
        assertEquals(id, id_obtained);
        assertEquals(presion, presion_obtained);
        assertEquals(fecha, fecha_obtained);
        assertEquals(sensor, sensor_obtained);
    }

    @Test
    @DisplayName("Comprueba que la medicion se crea correctamente con el constructor vacío")
    public void medicion_Constructor_Vacio() {
        // Arrange

        // Act
        Medicion medicion_vacia = new Medicion();

        // Assert
        assertEquals(0, medicion_vacia.getId());
        assertEquals(0.0, medicion_vacia.getPresion());
        assertEquals(null, medicion_vacia.getFecha());
        assertEquals(null, medicion_vacia.getSensor());
    }

    @Test
    @DisplayName("Comprueba que el id se obtiene correctamente")
    public void id_getId_Correcto() {
        // Arrange
        int id = 1;
        medicion.setId(id);
        
        // Act
        int id_obtained = medicion.getId();

        // Assert
        assertEquals(id, id_obtained);   
    }

    @Test
    @DisplayName("Comprueba que la presion se obtiene correctamente")
    public void presion_getPresion_Correcto() {
        // Arrange
        double presion = 1013.25;
        medicion.setPresion(presion);

        // Act
        double presion_obtained = medicion.getPresion();

        // Assert
        assertEquals(presion, presion_obtained);
    }

    @Test
    @DisplayName("Comprueba que la fecha se obtiene correctamente")
    public void fecha_getFecha_Correcto() {
        // Arrange
        String fecha = "2024-06-01";
        medicion.setFecha(fecha);

        // Act
        String fecha_obtained = medicion.getFecha();

        // Assert
        assertEquals(fecha, fecha_obtained);
    }

    @Test
    @DisplayName("Comprueba que el sensor se obtiene correctamente")
    public void sensor_getSensor_Correcto() {   
        // Arrange
        Sensor sensor = new Sensor();
        medicion.setSensor(sensor);

        // Act
        Sensor sensor_obtained = medicion.getSensor();

        // Assert
        assertEquals(sensor, sensor_obtained);
    }
}
