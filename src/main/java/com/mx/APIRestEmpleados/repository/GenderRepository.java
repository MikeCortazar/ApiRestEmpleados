package com.mx.APIRestEmpleados.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.APIRestEmpleados.model.Genders;

public interface GenderRepository  extends JpaRepository<Genders, Integer>{

}
