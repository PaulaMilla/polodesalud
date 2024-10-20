package com.ubiobio.polodesalud.rest;

import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.service.ClienteSuscritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cliente_suscrito")
public class ClienteSuscritoController {

    private final ClienteSuscritoService clienteSuscritoService;

    @Autowired
    public ClienteSuscritoController(ClienteSuscritoService clienteSuscritoService) {
        this.clienteSuscritoService = clienteSuscritoService;
    }

    // Listar todos los clientes suscritos
    @GetMapping
    public List<ClienteSuscritoDTO> listar() {
        return clienteSuscritoService.listarTodos();
    }

    // Agregar un nuevo cliente suscrito
    @PostMapping
    public ClienteSuscritoDTO agregarClienteSuscrito(@RequestBody ClienteSuscritoDTO clienteSuscritoDTO) {
        return clienteSuscritoService.agregarClienteSuscrito(clienteSuscritoDTO);
    }

    // Buscar un cliente suscrito por su ID
    @GetMapping("/{id_user}")
    public ClienteSuscritoDTO buscarClienteSuscritoPorId(@PathVariable Long id_user) {
        Optional<ClienteSuscritoDTO> clienteSuscritoDTO = clienteSuscritoService.buscarPorId(id_user);
        return clienteSuscritoDTO.orElse(null); // Maneja el caso de que no se encuentre
    }

    // Eliminar un cliente suscrito por su ID
    @DeleteMapping("/{id_user}")
    public void eliminarClienteSuscrito(@PathVariable Long id_user) {
        clienteSuscritoService.eliminarClienteSuscrito(id_user);
    }
}