package com.smartstep.Plantilla.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.smartstep.Plantilla.model.Medicion;
import com.smartstep.Plantilla.model.MedicionService;
import com.smartstep.Plantilla.model.SensorService;


@Controller
public class MedicionViewController {

	@Autowired
    private MedicionService medicionService;

    @Autowired
    private SensorService sensorService;
	
	/*---Devuelve el formulario de index de cuentas---*/
	@GetMapping("/")
	public String indexMedicionView() {
		return "index";
	}

	/*---Devuelve el formulario para anyadir una nueva cuenta con una cuenta vacia---*/
	@GetMapping("/addMedicion")
	public String addMedicionView(Model model) {
		model.addAttribute("medicion", new Medicion());
		model.addAttribute("sensores", sensorService.obtenerTodosLosSensores());
		return "addMedicion";
	}

	/*---Devuelve el formulario para listar las cuentas del sistema---*/
	@GetMapping("/listMedicion")
	public String listMedicionView(Model model) {
		
		model.addAttribute("mediciones", medicionService.obtenerTodasLasMediciones());
		
		return "listMedicion";
	}


	/*---Devuelve el formulario para editar una Medicion---*/
	@GetMapping("/updateMedicion/{id}")
	public String updateMedicionView(@PathVariable("id") int id, Model model) {

		model.addAttribute("medicion", medicionService.obtenerMedicionPorId(id));
		model.addAttribute("sensores", sensorService.obtenerTodosLosSensores());
		return "updateMedicion";
	}
    
}
