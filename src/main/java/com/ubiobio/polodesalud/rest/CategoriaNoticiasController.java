package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.CategoriaNoticias;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.repository.CategoriaNoticiasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria_noticias")
public class CategoriaNoticiasController {

    private final CategoriaNoticiasRepository categoriaNoticiasRepository;

    @Autowired
    public CategoriaNoticiasController(CategoriaNoticiasRepository categoriaNoticiasRepository) {
        this.categoriaNoticiasRepository = categoriaNoticiasRepository;
    }

    @GetMapping
    public List<CategoriaNoticias> listar() {
        return (List<CategoriaNoticias>) categoriaNoticiasRepository.findAll();
    }

    @PostMapping
    public CategoriaNoticias agregarCategoriaNoticias(@RequestBody CategoriaNoticias categoriaNoticias) {
        return categoriaNoticiasRepository.save(categoriaNoticias);
    }

    @GetMapping("/{id_categorian}")
    public CategoriaNoticias buscarCategoriaNoticiasPorId(@PathVariable int id_categorian) {
        return categoriaNoticiasRepository.findById(id_categorian).orElse(null);
    }

    // Nuevo endpoint para obtener noticias de una categoría específica
    @GetMapping("/{id_categorian}/noticias")
    public List<Noticia> listarNoticiasPorCategoria(@PathVariable int id_categorian) {
        CategoriaNoticias categoria = categoriaNoticiasRepository.findById(id_categorian).orElse(null);
        if (categoria != null) {
            return categoria.getNoticias(); // Retorna las noticias asociadas a la categoría
        } else {
            return null; // O puedes lanzar una excepción de tipo "Not Found"
        }
    }

    @DeleteMapping("/{id_categorian}")
    public void eliminarCategoriaNoticias(@PathVariable int id_categorian) {
        categoriaNoticiasRepository.deleteById(id_categorian);
    }
}

