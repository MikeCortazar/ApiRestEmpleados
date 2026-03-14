package com.mx.APIRestEmpleados.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.APIRestEmpleados.model.EmpleadoHoras;
import com.mx.APIRestEmpleados.repository.EmpleadoHorasRepository;
import com.mx.APIRestEmpleados.repository.EmployeesRepository;

@Service
public class EmpleadoHorasServImp {

	@Autowired
	EmpleadoHorasRepository empHoraRepo;

	@Autowired
	EmployeesRepository empRepo;

	@Transactional(readOnly = true)
	public List<EmpleadoHoras> mostrar() {
		return empHoraRepo.findAll();
	}

	@Transactional
	public boolean guardar(EmpleadoHoras empHrs) {
		if (empRepo.existsById(empHrs.getEmployee().getIdEmpleado()) && 
			!empHoraRepo.existsById(empHrs.getIdHoras())) {

			empHoraRepo.save(empHrs);
			return true;
		}
		return false;
	}

}
