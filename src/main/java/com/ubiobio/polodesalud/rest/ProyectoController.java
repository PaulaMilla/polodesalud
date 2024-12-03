package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/proyecto")
public class ProyectoController {
    private final ProyectoService proyectoService;

    @Autowired
    public ProyectoController(ProyectoService proyectoService) { this.proyectoService = proyectoService; }

    @PostMapping
    public ProyectoDTO agregarProyecto(@RequestBody ProyectoDTO proyectoDTO) {
        return proyectoService.agregarProyecto(proyectoDTO);
    }

    @ResponseBody
    @GetMapping("/{id_proyecto}")
    public ProyectoDTO buscarProyectoPorId(@PathVariable Integer id_proyecto) {
        Optional<ProyectoDTO> proyectoDTO = proyectoService.buscarPorId(id_proyecto);
        return proyectoDTO.orElse(null);
    }

    @DeleteMapping("/{id_proyecto}")
    public void eliminarProyecto(@PathVariable Integer id_proyecto) {
        proyectoService.eliminarProyecto(id_proyecto);
    }

    @PostMapping("/crearProyecto")
    public String crearProyecto(@ModelAttribute("proyecto") ProyectoDTO proyectoDTO) {
        proyectoService.agregarProyecto(proyectoDTO);
        return "redirect:/admin/adminProyectos"; // Redirige a la lista de proyectos después de guardar
    }
}

