package com.miempresa.miapi.repository;

import com.miempresa.miapi.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
   
}