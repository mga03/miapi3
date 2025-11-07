package com.miempresa.miapi.controller;

import com.miempresa.miapi.model.Tarea;
import com.miempresa.miapi.repository.TareaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaRepository tareaRepository;

    public TareaController(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

   
    @GetMapping
    public List<Tarea> listarTareas() {
        return tareaRepository.findAll();
    }
    
   
    @GetMapping("/proyecto/{proyectoId}")
    public List<Tarea> listarTareasPorProyecto(@PathVariable Long proyectoId) {
        return tareaRepository.findByProyectoId(proyectoId);
    }
    
   
    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea tarea) {
        return tareaRepository.save(tarea);
    }

   
}