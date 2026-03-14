package com.mx.APIRestEmpleados.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="EMPLOYEES")
@Data
public class Employees {

	@Id
	@Column(name="ID")
	private Integer idEmpleado;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="GENDER_ID")
	private Genders gender;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="JOB_ID")
	private Jobs job;
	
	@Column(name="NAME")
	private String nombreEmp;
	
	@Column(name="LAST_NAME")
	private String appellidoPat;
	
	@Column(name="BIRTHDATE")
	private LocalDate fechaNac; 
	

	@OneToMany(mappedBy= "employee", cascade = CascadeType.ALL)
	@JsonIgnore //para omitir una propiedad o lista de propiedades
	private List<EmpleadoHoras> lista = new ArrayList<>();
}
