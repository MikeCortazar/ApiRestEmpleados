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

import com.mx.APIRestEmpleados.model.EmpleadoHoras;
import com.mx.APIRestEmpleados.service.EmpleadoHorasServImp;

@RestController
@RequestMapping(path = "horas/v1")
@CrossOrigin
public class EmpleadoHorasWebService {
	@Autowired
	EmpleadoHorasServImp empHorasServImp;

	@GetMapping(path = "mostrar")
	public ResponseEntity<?> mostrar() {
		List<EmpleadoHoras> horasEnc;
		horasEnc = empHorasServImp.mostrar();
		return new ResponseEntity<>(horasEnc, HttpStatus.OK);
	}

	@PostMapping(path="guardar")
	public ResponseEntity<String>guardar(@RequestBody EmpleadoHoras empHrs){
		boolean seGuardo = empHorasServImp.guardar(empHrs);
		
		if(seGuardo) {
			return ResponseEntity.status(HttpStatus.CREATED)
					.body("Horas guardadas exitosamente.");
		}else
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body("Error: El Empleado no existe o el ID de este registro de horas ya esta ocupado");
			
		
	}
}
