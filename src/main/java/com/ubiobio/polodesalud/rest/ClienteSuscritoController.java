package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/cliente_suscrito")
public class ClienteSuscritoController {

    private final ClienteSuscritoRepository clienteSuscritoRepository;

    @Autowired
    public ClienteSuscritoController(ClienteSuscritoRepository clienteSuscritoRepository) {
        this.clienteSuscritoRepository = clienteSuscritoRepository;
    }

    @GetMapping
    public List<ClienteSuscrito> listar() {
        return (List<ClienteSuscrito>) clienteSuscritoRepository.findAll();
    }

    @PostMapping
    public ClienteSuscrito agregarClienteSuscrito(@RequestBody ClienteSuscrito clienteSuscrito) {
        return clienteSuscritoRepository.save(clienteSuscrito);
    }

    @GetMapping("/{id_user}")
    public ClienteSuscrito buscarClienteSuscritoPorId(@PathVariable Long id) {
        return clienteSuscritoRepository.findById(id).get();
    }

    @DeleteMapping("/{id_user}")
    public void deleteBook(@PathVariable Long id) {
        clienteSuscritoRepository.deleteById(id);
    }

}
