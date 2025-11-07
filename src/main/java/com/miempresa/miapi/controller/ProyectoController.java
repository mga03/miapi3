package com.miempresa.miapi.controller;

import com.miempresa.miapi.model.Proyecto;
import com.miempresa.miapi.repository.ProyectoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos") 
public class ProyectoController {

    private final ProyectoRepository proyectoRepository;

   
    public ProyectoController(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    
    @GetMapping
    public List<Proyecto> listarProyectos() {
        return proyectoRepository.findAll();
    }

  
    @GetMapping("/{id}")
    public Proyecto obtenerProyecto(@PathVariable Long id) {
        return proyectoRepository.findById(id).orElse(null);
    }

  
    @PostMapping
    public Proyecto crearProyecto(@RequestBody Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }
    
 
    @PutMapping("/{id}")
    public Proyecto actualizarProyecto(@PathVariable Long id, @RequestBody Proyecto proyecto) {
       
        proyecto.setId(id); 
        return proyectoRepository.save(proyecto);
    }

    
    @DeleteMapping("/{id}")
    public void eliminarProyecto(@PathVariable Long id) {
        proyectoRepository.deleteById(id);
    }
}