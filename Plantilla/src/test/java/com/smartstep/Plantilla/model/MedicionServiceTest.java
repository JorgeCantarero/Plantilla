package com.smartstep.Plantilla.model;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MedicionServiceTest {

    @Mock
    private RepositoryMedicion repositoryMedicion;

    @Mock
    private RepositorySensor repositorySensor;

    @InjectMocks
    private MedicionService medicionService;

    @Test
    void creaMedicionAsociadaAlSensorIndicado() {
        Sensor sensor = new Sensor();
        Medicion medicion = new Medicion(10, 120.5, "2026-12-07", null);
        when(repositorySensor.findById(3)).thenReturn(Optional.of(sensor));
        when(repositoryMedicion.saveAndFlush(medicion)).thenReturn(medicion);

        Medicion resultado = medicionService.crearMedicionParaSensor(3, medicion);

        assertSame(sensor, resultado.getSensor());
        assertSame(medicion, resultado);
        verify(repositoryMedicion).saveAndFlush(medicion);
    }

    @Test
    void noCreaMedicionSiElSensorNoExiste() {
        Medicion medicion = new Medicion(10, 120.5, "2026-12-07", null);
        when(repositorySensor.findById(3)).thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> medicionService.crearMedicionParaSensor(3, medicion));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
        verify(repositoryMedicion, never()).saveAndFlush(medicion);
    }
}
