package com.mx.APIRestEmpleados.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.APIRestEmpleados.model.Employees;
import com.mx.APIRestEmpleados.repository.GenderRepository;
import com.mx.APIRestEmpleados.repository.JobsRepository;
import com.mx.APIRestEmpleados.service.EmployeesServImp;

@RestController
@RequestMapping(path ="empleados")
@CrossOrigin
public class EmployeesWebService {

	@Autowired
	EmployeesServImp empServImp;
	
		
	@GetMapping(path="mostrar")
	public ResponseEntity<?> mostrar(){
		List<Employees> empleadoEnc = empServImp.mostrar();
		return new ResponseEntity<>(empleadoEnc,HttpStatus.OK);
	}
	
	@PostMapping(path="guardar")
	public ResponseEntity<?> guardar(@RequestBody Employees empleado) {
		try {
			String response = empServImp.guardar(empleado);
			if(response.equals("idEmployeesExiste")) {
				return new ResponseEntity<>("No se puede crear el registro, Numero de Empleado ocupado",HttpStatus.OK);
			}else if(response.equals("idGeneroNoExiste")) {
				return new ResponseEntity<>("No se puede guardar, Genero inválido",HttpStatus.OK);
			}else if(response.equals("idJobNoExiste")) {
				return new ResponseEntity<>("No se puede guardar, Puesto inválido",HttpStatus.OK);
			}else if(response.equals("nombreYaExiste")) {
				return new ResponseEntity<>("No se puede guardar, el Nombre ingresado ya fue registrado",HttpStatus.OK);
			}else if(response.equals("menorEdad")) {
				return new ResponseEntity<>("No se puede guardar, el empleado es menor de edad",HttpStatus.OK);
			}else				
				return new ResponseEntity<>(empleado,HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<>("Error al guardar "+e.getMessage(),HttpStatus.BAD_REQUEST);
		}
		
	}
}
