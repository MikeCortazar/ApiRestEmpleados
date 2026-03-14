package com.mx.APIRestEmpleados.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.APIRestEmpleados.model.Employees;
import com.mx.APIRestEmpleados.model.Genders;
import com.mx.APIRestEmpleados.model.Jobs;
///import com.mx.APIRestEmpleados.repository.EmpleadoHorasRepository;
import com.mx.APIRestEmpleados.repository.EmployeesRepository;
import com.mx.APIRestEmpleados.repository.GenderRepository;
import com.mx.APIRestEmpleados.repository.JobsRepository;

@Service
public class EmployeesServImp {

	@Autowired
	EmployeesRepository empRepo;

	@Autowired
	GenderRepository generoRepo;

	@Autowired
	JobsRepository jobRepo;

	@Transactional(readOnly = true)
	public List<Employees> mostrar() {
		return empRepo.findAll();
	}

	private Optional<Integer> mayoriaEdad(LocalDate fechaNac) {
		int edad = Period.between(fechaNac, LocalDate.now()).getYears();
		return (edad <= 18) ? Optional.of(edad) : Optional.empty();
	}

	@Transactional
	public String guardar(Employees empleado) {
		//Validar que el id del registro no exista
		Employees idEmpEncontrado = empRepo.findById(empleado.getIdEmpleado()).orElse(null);	
		//Validacion Genero Existe
		Genders generoEncontrado = generoRepo.findById(empleado.getGender().getIdGen()).orElse(null);
		//Validacion Job Existe
		Jobs jobEncontrado = jobRepo.findById(empleado.getJob().getIdJob()).orElse(null);
		//Validacion Nombre no registrado (ya existente)
		boolean nombreEncontrado = empRepo.existsByNombreEmpAndAppellidoPatIgnoreCase(empleado.getNombreEmp(),empleado.getAppellidoPat());
		//Validacion mayor de Edad
		Optional<Integer> resultadoEdad = mayoriaEdad(empleado.getFechaNac());
		//Las filtro cada una en un if anidado por separado para poder mostrar el resultado de cada una cuando no se cumpla.
	if(idEmpEncontrado==null) {	
		if (generoEncontrado != null) {
			if (jobEncontrado != null) {
				if (nombreEncontrado != true) {
					if (resultadoEdad.isEmpty()) {
						empRepo.save(empleado);
						return "guardado";
					} else
						return "menorEdad";
				} else
					return "nombreYaExiste";
			} else
				return "idJobNoExiste";
		} else
			return "idGeneroNoExiste";
	 }else
		 return "idEmployeesExiste";
	}

//	@Transactional
//	public boolean guardar(Employees empleado) {
//		boolean flag = false;
//		Optional<Integer> resultadoEdad = mayoriaEdad(empleado.getFechaNac());
//		for(Employees e : mostrar()) {
//			if(e.getNombreEmp().equals(empleado.getNombreEmp())) {
//				flag = true;
//			break;
//			}else if(resultadoEdad.isEmpty()) {
//				flag = true;
//			}
//			
//		}
//		if(!flag) 
//			empRepo.save(empleado);
//		return flag;
//	}
}
