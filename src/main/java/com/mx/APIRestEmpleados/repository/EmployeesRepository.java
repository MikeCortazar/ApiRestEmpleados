package com.mx.APIRestEmpleados.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;


import com.mx.APIRestEmpleados.model.Employees;

public interface EmployeesRepository extends JpaRepository<Employees, Integer>{

	boolean existsByNombreEmpAndAppellidoPatIgnoreCase(String nombreEmp, String appellidoPat);
	
//	
	
//	@Transactional(readOnly=true)
//	@Query(value = "SELECT COUNT(*) FROM EMPLOYEES WHERE NAME=?NAME",nativeQuery =true)
//	public List<Employees> findByNombreCompleto(@Param("NAME") String genero);
//@Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM Usuario u WHERE u.nombre = :nom AND u.apellidos = :ape")
//	boolean validarExistencia(@Param("nom") String nombre, @Param("ape") String apellidos);
//	
	
}
