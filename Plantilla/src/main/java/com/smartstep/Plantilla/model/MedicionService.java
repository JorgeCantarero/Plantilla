package com.smartstep.Plantilla.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service 
public class MedicionService {
    @Autowired 
    RepositoryMedicion repositoryMedicion;

    @Autowired
    RepositorySensor repositorySensor;

    public Medicion guardarMedicion(Medicion medicion) {
        if (repositoryMedicion.existsById(medicion.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe una medición con ese ID");
        }
        return repositoryMedicion.saveAndFlush(medicion);
    }

    public Medicion obtenerMedicionPorId(int id) {
        return repositoryMedicion.findById(id).orElse(null);
    }

    public void eliminarMedicion(int id) {
        if (!repositoryMedicion.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No se encontró la medición");
        }
        repositoryMedicion.deleteById(id);
    }

    public void eliminarMedicion(Medicion medicion) {
        if (!repositoryMedicion.existsById(medicion.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No se encontró la medición");
        }
        repositoryMedicion.delete(medicion);
    }

    public void actualizarMedicion(Medicion medicion) {
        if (!repositoryMedicion.existsById(medicion.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No se encontró la medición");
        }
        Medicion existente = repositoryMedicion.findById(medicion.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la medición"));

        existente.setPresion(medicion.getPresion());
        existente.setFecha(medicion.getFecha());

        if (medicion.getSensor() == null) {
            existente.setSensor(null);
        } else {
            Sensor sensor = repositorySensor.findById(medicion.getSensor().getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "No se encontró el sensor"));
            existente.setSensor(sensor);
        }

        repositoryMedicion.saveAndFlush(existente);
    }

    public List<Medicion> obtenerTodasLasMediciones() {
        return repositoryMedicion.findAll();
    }

      //necesario para crear una medicion para un sensor especifico
    public Medicion crearMedicionParaSensor(int sensorId, Medicion medicion) {
        if (repositoryMedicion.existsById(medicion.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe una medición con ese ID");
        }

        Sensor sensor = repositorySensor.findById(sensorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el sensor"));
        medicion.setSensor(sensor);
        return repositoryMedicion.saveAndFlush(medicion);
    }
}
