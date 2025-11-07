package com.miempresa.miapi.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarea") // Nombre de la tabla corregido a 'tarea'
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // Usamos Integer porque el tipo de DB es INT

    @Column(nullable = false)
    private String titulo;
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "fecha_limite")
    private LocalDate fechaLimite;
    
    private String prioridad;
    
    @Column(nullable = false)
    private String estado;
    
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    // --- RELACIONES MANY-TO-ONE (Configuradas con EAGER para evitar LazyInitializationException) ---

    // 1. Proyecto al que pertenece la tarea
    @ManyToOne(fetch = FetchType.EAGER) // <--- EAGER para solución 500
    @JoinColumn(name = "proyecto_id", nullable = false)
    @JsonIgnoreProperties({"tareas", "handler", "hibernateLazyInitializer"}) // Evita bucle con el Proyecto
    private Proyecto proyecto;

    // 2. Usuario que creó la tarea
    @ManyToOne(fetch = FetchType.EAGER) // <--- EAGER para solución 500
    @JoinColumn(name = "creador_id", nullable = false)
    @JsonIgnoreProperties({"tareasCreadas", "proyectosLiderados", "handler", "hibernateLazyInitializer"}) // Evita bucle con Usuario
    private Usuario creador;

    // 3. Usuario asignado para realizar la tarea
    @ManyToOne(fetch = FetchType.EAGER) // <--- EAGER para solución 500
    @JoinColumn(name = "asignado_a_id", nullable = false)
    @JsonIgnoreProperties({"tareasAsignadas", "proyectosLiderados", "handler", "hibernateLazyInitializer"}) // Evita bucle con Usuario
    private Usuario asignadoA;


    // --- Constructor vacío requerido por JPA ---
    public Tarea() {}

    // --- Getters y Setters ---

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaLimite() { return fechaLimite; }
    public void setFechaLimite(LocalDate fechaLimite) { this.fechaLimite = fechaLimite; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { this.proyecto = proyecto; }

    public Usuario getCreador() { return creador; }
    public void setCreador(Usuario creador) { this.creador = creador; }

    public Usuario getAsignadoA() { return asignadoA; }
    public void setAsignadoA(Usuario asignadoA) { this.asignadoA = asignadoA; }
}