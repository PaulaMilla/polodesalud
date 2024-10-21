package com.ubiobio.polodesalud.rest;
import com.ubiobio.polodesalud.model.Recibe;
import com.ubiobio.polodesalud.model.ClienteNoticiaId;
import com.ubiobio.polodesalud.repository.RecibeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/recibe")
public class RecibeController {

    private final RecibeRepository recibeRepository;

    @Autowired
    public RecibeController(RecibeRepository recibeRepository) {
        this.recibeRepository = recibeRepository;
    }

    @GetMapping
    public List<Recibe> listar() {
        return (List<Recibe>) recibeRepository.findAll();
    }

    @PostMapping
    public Recibe agregarRecibe(@RequestBody Recibe recibe) {
        return recibeRepository.save(recibe);
    }

    @GetMapping("/{id_user}/{id_publicacion}")
    public Recibe buscarRecibePorId(@PathVariable int id_user, @PathVariable int id_publicacion) {
        ClienteNoticiaId recibeId = new ClienteNoticiaId(id_user, id_publicacion);
        return recibeRepository.findById(recibeId).orElse(null);
    }

    @DeleteMapping("/{id_user}/{id_publicacion}")
    public void eliminarRecibe(@PathVariable int id_user, @PathVariable int id_publicacion) {
        ClienteNoticiaId recibeId = new ClienteNoticiaId(id_user, id_publicacion);
        recibeRepository.deleteById(recibeId);
    }
}