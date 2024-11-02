package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.model.CreadorContenido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/creador_contenido")
public class CreadorContenidoController {

    private final CreadorContenidoRepository creadorContenidoRepository;

    @Autowired
    public CreadorContenidoController(CreadorContenidoRepository CreadorContenidoRepository) {
        this.creadorContenidoRepository = CreadorContenidoRepository;
    }

    @GetMapping
    public List<CreadorContenido> listar() {
        return (List<CreadorContenido>) creadorContenidoRepository.findAll();
    }

    @PostMapping
    public CreadorContenido agregarCreadorContenido(@RequestBody CreadorContenido creadorContenido) {
        return creadorContenidoRepository.save(creadorContenido);
    }

    @GetMapping("/{id_user}")
    public CreadorContenido buscarCreadorContenidoPorId(@PathVariable Integer id_user) {
        return creadorContenidoRepository.findById(id_user).get();
    }

    @DeleteMapping("/{id_user}")
    public void deletecreadorContenido(@PathVariable Integer id) {
        creadorContenidoRepository.deleteById(id);
    }

}