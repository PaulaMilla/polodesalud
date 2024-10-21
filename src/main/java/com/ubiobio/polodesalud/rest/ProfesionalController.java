package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.ProfesionalDTO;
import com.ubiobio.polodesalud.service.ProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profesional")
public class ProfesionalController {

    private final ProfesionalService profesionalService;

    @Autowired
    public ProfesionalController(ProfesionalService profesionalService) {
        this.profesionalService = profesionalService;
    }

    // Listar todos los profesionales
    @GetMapping
    public List<ProfesionalDTO> listar() {
        return profesionalService.listarTodas();
    }

    // Agregar un nuevo profesional
    @PostMapping
    public ProfesionalDTO agregarNoticia(@RequestBody ProfesionalDTO profesionalDTO) {
        return profesionalService.agregarProfesional(profesionalDTO);
    }

    // Buscar un profesional por su ID
    @GetMapping("/{id}")
    public ProfesionalDTO buscarProfesionalPorId(@PathVariable Integer id) {
        Optional<ProfesionalDTO> profesionalDTO = profesionalService.buscarPorId(id);
        return profesionalDTO.orElse(null);
    }

    // Eliminar un profesional por su ID
    @DeleteMapping("/{id}")
    public void eliminarProfesional(@PathVariable Integer id) {
        profesionalService.eliminarNoticia(id);
    }


}
