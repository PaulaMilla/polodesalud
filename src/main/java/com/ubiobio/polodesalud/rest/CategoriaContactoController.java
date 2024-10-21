package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.CategoriaContacto;
import com.ubiobio.polodesalud.repository.CategoriaContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;




@RestController
@RequestMapping("/categoria_contacto")
public class CategoriaContactoController {
    private final CategoriaContactoRepository categoriaContactoRepository;

    @Autowired
    public CategoriaContactoController(CategoriaContactoRepository categoriaContactoRepository) {
        this.categoriaContactoRepository = categoriaContactoRepository;
    }

    @GetMapping
    public List<CategoriaContacto> listar() {
        return (List<CategoriaContacto>) categoriaContactoRepository.findAll();
    }

    @PostMapping
    public CategoriaContacto agregarCategoriaContacto(@RequestBody CategoriaContacto categoriaContacto){
        return categoriaContactoRepository.save(categoriaContacto);
    }

    @GetMapping("/{id_categoriac}")
    public CategoriaContacto buscarCategoriaContactoPorId(@PathVariable int id_categoriac) {
        return categoriaContactoRepository.findById(id_categoriac).orElse(null);
    }

    @DeleteMapping("/{id_categoriac}")
    public void eliminarCategoriaContacto(@PathVariable int id_categoriac) {
        categoriaContactoRepository.deleteById(id_categoriac);
    }
}




