package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.CategoriaProyecto;
import com.ubiobio.polodesalud.repository.CategoriaProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categoria_proyecto")
public class CategoriaProyectoController {
    private final CategoriaProyectoRepository categoriaProyectoRepository;

    @Autowired
    public CategoriaProyectoController(CategoriaProyectoRepository categoriaProyectoRepository) {
        this.categoriaProyectoRepository = categoriaProyectoRepository;
    }

    @GetMapping
    public List<CategoriaProyecto> listar() {
        return (List<CategoriaProyecto>) categoriaProyectoRepository.findAll();
    }

    @PostMapping
    public CategoriaProyecto agregarCategoriaProyecto(@RequestBody CategoriaProyecto categoriaProyecto) {
        return categoriaProyectoRepository.save(categoriaProyecto);
    }

    @GetMapping("/{id_categoriap}")
    public CategoriaProyecto buscarCategoriaProyectoPorId(@PathVariable int id_categoriap) {
        return categoriaProyectoRepository.findById(id_categoriap).orElse(null);
    }

    @DeleteMapping("/{id_categoriap}")
    public void eliminarCategoriaProyecto(@PathVariable int id_categoriap) {
        categoriaProyectoRepository.deleteById(id_categoriap);
    }
}
