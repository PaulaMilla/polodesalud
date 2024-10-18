package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.Profesional;
import com.ubiobio.polodesalud.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profesional")
public class ProfesionalController {

    private final ProfesionalRepository profesionalRepository;

    @Autowired
    public ProfesionalController(ProfesionalRepository profesionalRepository) {
        this.profesionalRepository = profesionalRepository;
    }

    @GetMapping
    public List<Profesional> listar() {
        return (List<Profesional>) profesionalRepository.findAll();
    }

    @PostMapping
    public Profesional agregarProfesional(@RequestBody Profesional profesional) {
        return profesionalRepository.save(profesional);
    }

    @GetMapping("/{id_user}")
    public Profesional buscarProfesionalPorId(@PathVariable Long id) {
        return profesionalRepository.findById(id).get();
    }

    @DeleteMapping("/{id_user}")
    public void deleteProfesional(@PathVariable Long id) {
        ProfesionalRepository.deleteById(id);
    }


}
