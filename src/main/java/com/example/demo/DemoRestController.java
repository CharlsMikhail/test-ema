package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {
	
	@Autowired
	private RepoEstudiante repo;
	
	@GetMapping("/consultar/{id}")
	public Estudiante consultar(@PathVariable("id") int id) {
		//Estudiante e = new Estudiante(id, "Estudiante "+id,"estudainte"+id+"@gmail.com");
		Estudiante e = null;
		e = repo.findById(id).get();
		return e;
	}
	
	@PostMapping("/registrar")
	public Estudiante registrar(@RequestBody Estudiante e) {
		System.out.println("Ejecutando registrar");
		System.out.println(e);
		repo.save(e);
		return e;
	}
	
	@PostMapping("/eliminar/{id}")
	public Estudiante eliminar(@PathVariable("id") int id) {
		Estudiante e = null;
		e = repo.findById(id).get();
		repo.delete(e);
		return e;
	}
	
	@PostMapping("/actualizar")
	public Estudiante actualizar(@RequestBody Estudiante nuevo) {
		Estudiante actual = null;
		actual = repo.findById(nuevo.getId()).get();
		
		actual.setNombre(nuevo.getNombre());
		actual.setEmail(nuevo.getEmail());
		
		repo.save(actual);
		return actual;
		
	}

}
