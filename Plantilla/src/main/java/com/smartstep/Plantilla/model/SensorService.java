package com.smartstep.Plantilla.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SensorService {
    @Autowired 
    RepositorySensor repositorySensor;

    public void guardarSensor(Sensor sensor) {
        if (repositorySensor.existsById(sensor.getId())) {
            throw new RuntimeException("Ya existe un sensor con ese ID");
        }
        repositorySensor.saveAndFlush(sensor);
    }

    public Sensor obtenerSensorPorId(int id) {
        return repositorySensor.findById(id).orElse(null);
    }

    public void eliminarSensor(int id) {
        if (!repositorySensor.existsById(id)) {
            throw new RuntimeException("No se encontró el sensor");
        }
        repositorySensor.deleteById(id);
    }

    public void actualizarSensor(Sensor sensor) {
        if (!repositorySensor.existsById(sensor.getId())) {
            throw new RuntimeException("No se encontró el sensor");
        }
        repositorySensor.save(sensor);
    }

    public List<Sensor> obtenerTodosLosSensores() {
        return repositorySensor.findAll();
    }
}
