package com.miempresa.miapi.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String email;
    private String telefono;
    private String password_hash;
    private LocalDateTime fecha_registro;
    private Integer rol_id;
    private Boolean activo;
    private Boolean fichaje_activo;

    // Getters y Setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getPassword_hash() {
        return password_hash;
    }
    public void setPassword_hash(String password_hash) {
        this.password_hash = password_hash;
    }

    public LocalDateTime getFecha_registro() {
        return fecha_registro;
    }
    public void setFecha_registro(LocalDateTime fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public Integer getRol_id() {
        return rol_id;
    }
    public void setRol_id(Integer rol_id) {
        this.rol_id = rol_id;
    }

    public Boolean getActivo() {
        return activo;
    }
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Boolean getFichaje_activo() {
        return fichaje_activo;
    }
    public void setFichaje_activo(Boolean fichaje_activo) {
        this.fichaje_activo = fichaje_activo;
    }
}
