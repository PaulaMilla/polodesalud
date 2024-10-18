package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.Proyecto;
import com.ubiobio.polodesalud.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/proyecto")
public class ProyectoController {
    private final ProyectoRepository proyectoRepository;

    @Autowired
    public ProyectoController(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    @GetMapping
    public List<Proyecto> listar() {
        return (List<Proyecto>) proyectoRepository.findAll();
    }

    @PostMapping
    public Proyecto agregarProyecto(@RequestBody Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    @GetMapping("/{id_proyecto}")
    public Proyecto buscarProyectoPorId(@PathVariable Long id_proyecto) {
        return proyectoRepository.findById(id_proyecto).orElse(null);
    }

    @DeleteMapping("/{id_proyecto}")
    public void eliminarProyecto(@PathVariable Long id_proyecto) {
        proyectoRepository.deleteById(id_proyecto);
    }
}

