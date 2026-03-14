package com.mx.APIRestEmpleados.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="EMPLOYEE_WORKED_HOURS")
@Data
public class EmpleadoHoras {
	
	@Id
	@Column(name="ID")
	private Integer idHoras;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="EMPLOYEE_ID")
	private Employees employee;
	
	@Column(name="WORKED_HOURS")
	private Integer horas;
	
	@Column(name="WORKED_DATE")
	private LocalDate fechaDeHora;
}
