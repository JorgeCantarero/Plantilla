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

    //necesario para crear una medicion para un sensor especifico
    public Medicion crearMedicionParaSensor(int sensorId, Medicion medicion) {
        Sensor sensor = repositorySensor.findById(sensorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró el sensor"));
        medicion.setSensor(sensor);
        return repositoryMedicion.saveAndFlush(medicion);
    }

    public void guardarMedicion(Medicion medicion) {
        repositoryMedicion.saveAndFlush(medicion);
    }

    public Medicion obtenerMedicionPorId(int id) {
        return repositoryMedicion.findById(id).orElse(null);
    }

    public void eliminarMedicion(int id) {
        repositoryMedicion.deleteById(id);
    }

    public void actualizarMedicion(Medicion medicion) {
        repositoryMedicion.save(medicion);
    }

    public List<Medicion> obtenerTodasLasMediciones() {
        return repositoryMedicion.findAll();
    }
}
