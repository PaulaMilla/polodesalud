package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.CategoriaNoticia;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.repository.CategoriaNoticiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria_noticia")
public class CategoriaNoticiaController {

    private final CategoriaNoticiaRepository categoriaNoticiaRepository;

    @Autowired
    public CategoriaNoticiaController(CategoriaNoticiaRepository categoriaNoticiaRepository) {
        this.categoriaNoticiaRepository = categoriaNoticiaRepository;
    }

    @GetMapping
    public List<CategoriaNoticia> listar() {
        return (List<CategoriaNoticia>) categoriaNoticiaRepository.findAll();
    }

    @PostMapping
    public CategoriaNoticia agregarCategoriaNoticias(@RequestBody CategoriaNoticia categoriaNoticia) {
        return categoriaNoticiaRepository.save(categoriaNoticia);
    }

    @GetMapping("/{id_categorian}")
    public CategoriaNoticia buscarCategoriaNoticiasPorId(@PathVariable int id_categorian) {
        return categoriaNoticiaRepository.findById(id_categorian).orElse(null);
    }

    // Nuevo endpoint para obtener noticias de una categoría específica
    @GetMapping("/{id_categorian}/noticias")
    public List<Noticia> listarNoticiasPorCategoria(@PathVariable int id_categorian) {
        CategoriaNoticia categoria = categoriaNoticiaRepository.findById(id_categorian).orElse(null);
        if (categoria != null) {
            return categoria.getNoticias(); // Retorna las noticias asociadas a la categoría
        } else {
            return null; // O puedes lanzar una excepción de tipo "Not Found"
        }
    }

    @DeleteMapping("/{id_categorian}")
    public void eliminarCategoriaNoticias(@PathVariable int id_categorian) {
        categoriaNoticiaRepository.deleteById(id_categorian);
    }
}
