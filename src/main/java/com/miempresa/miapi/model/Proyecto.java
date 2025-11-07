package com.miempresa.miapi.model;

import jakarta.persistence.*;


@Entity
@Table(name = "Proyectos") 
public class Proyecto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id; 

    private String nombre; 
    
    private String estado;

   
    public Proyecto() {}

 

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}