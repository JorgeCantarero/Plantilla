package com.smartstep.Plantilla.controller;

import java.util.List;
import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.smartstep.Plantilla.model.Medicion;
import com.smartstep.Plantilla.model.MedicionService;

@RestController
public class MedicionController {
    @Autowired 
    MedicionService medicionService;

    @GetMapping("/mediciones")
    public List<Medicion> obtenerTodasLasMediciones() {
        return medicionService.obtenerTodasLasMediciones();
    }

    //Devuelve la medición con el id proporcionado
    @GetMapping("/medicion/{id}")
    public Medicion obtenerMedicionPorId(@PathVariable int id) {
        return medicionService.obtenerMedicionPorId(id);
    }

    //Borra una medición con el id proporcionado
    @DeleteMapping("/medicion/{id}")
    public ResponseEntity<?> deleteMedicion(@PathVariable int id) {
        try {
            if (medicionService.obtenerMedicionPorId(id) == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("La medición no existe");
            }
            medicionService.eliminarMedicion(id);
            return ResponseEntity.ok().body("La medición se ha eliminado");
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error al eliminar la medición");
        }
    }

    @DeleteMapping("/medicion")
    public ResponseEntity<?> deleteMedicion(@RequestBody Medicion medicion) {
        try{
            medicionService.eliminarMedicion(medicion);
            return ResponseEntity.ok().body("La medición se ha eliminado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("Error al eliminar la medición");
        }
    }

    @PutMapping ("/medicion")
    public ResponseEntity<?> updateMedicion(@RequestBody Medicion medicion){
        try{
            medicionService.actualizarMedicion(medicion);
            return ResponseEntity.ok().body("La medición se ha actualizado");
        }
        catch(Exception e){
            return ResponseEntity.internalServerError().body("La medición no existe");
        }
    }

    // Crea una medición con el objeto Medicion recibido en formato JSON
    @PostMapping(value = "/medicion" , consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> saveMedicion(@RequestBody Medicion medicion) {
        try{
            medicionService.guardarMedicion(medicion);
            return ResponseEntity.ok().body("Una nueva medición se ha anyadido");
        }
        catch(ResponseStatusException e){
            return ResponseEntity.status(e.getStatusCode()).body(e.getReason());
        }
    }

     /* Se pone consumes = "application/x-www-form-urlencoded" para que funcione con formularios HTML */
	/*@PostMapping(value = "/medicion", consumes = "application/x-www-form-urlencoded")
	public ResponseEntity<?> saveMedicion(@ModelAttribute("medicion") Medicion medicion) {
		try {
			medicionService.guardarMedicion(medicion);
			return ResponseEntity.status(HttpStatus.SEE_OTHER)
					.location(URI.create("/listMedicion"))
					.build();
		} catch (Exception er) {
			return ResponseEntity.status(500).body("Error creando la medición: " + er.getMessage());
		}
	}*/

    @PostMapping(value = "/tomarMedicion", consumes = "application/x-www-form-urlencoded")
    public ResponseEntity<?> tomarMedicion(
            @ModelAttribute("medicion") Medicion medicion,
            @RequestParam("sensorId") int sensorId) {
        try {
            medicionService.crearMedicionParaSensor(sensorId, medicion);
            return ResponseEntity.status(HttpStatus.SEE_OTHER)
                    .location(URI.create("/listMedicion"))
                    .build();
        } catch (Exception er) {
            return ResponseEntity.status(500).body("Error creando la medición: " + er.getMessage());
        }
    }
}
