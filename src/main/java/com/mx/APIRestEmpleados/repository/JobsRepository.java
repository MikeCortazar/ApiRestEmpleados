package com.mx.APIRestEmpleados.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.APIRestEmpleados.model.Jobs;

public interface JobsRepository extends JpaRepository<Jobs, Integer>{

}
