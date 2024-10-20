package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteSuscritoService {

    private final ClienteSuscritoRepository clienteSuscritoRepository;

    @Autowired
    public ClienteSuscritoService(ClienteSuscritoRepository clienteSuscritoRepository) {
        this.clienteSuscritoRepository = clienteSuscritoRepository;
    }

    // Convertir entidad a DTO
    private ClienteSuscritoDTO convertirADTO(ClienteSuscrito clienteSuscrito) {
        return new ClienteSuscritoDTO(
                clienteSuscrito.getId(),
                clienteSuscrito.getFirstName(),
                clienteSuscrito.getApellido(),
                clienteSuscrito.getCorreo()
        );
    }

    // Convertir DTO a entidad
    private ClienteSuscrito convertirAEntidad(ClienteSuscritoDTO clienteSuscritoDTO) {
        ClienteSuscrito clienteSuscrito = new ClienteSuscrito(
                clienteSuscritoDTO.getNombre(),
                clienteSuscritoDTO.getApellido(),
                clienteSuscritoDTO.getCorreo()
        );
        return clienteSuscrito;
    }

    // Listar todos los clientes suscritos
    public List<ClienteSuscritoDTO> listarTodos() {
        List<ClienteSuscrito> clientes = (List<ClienteSuscrito>) clienteSuscritoRepository.findAll();
        return clientes.stream().map(this::convertirADTO).collect(Collectors.toList());
    }

    // Agregar un nuevo cliente suscrito
    public ClienteSuscritoDTO agregarClienteSuscrito(ClienteSuscritoDTO clienteSuscritoDTO) {
        ClienteSuscrito cliente = convertirAEntidad(clienteSuscritoDTO);
        ClienteSuscrito clienteGuardado = clienteSuscritoRepository.save(cliente);
        return convertirADTO(clienteGuardado);
    }

    // Buscar un cliente suscrito por su ID
    public Optional<ClienteSuscritoDTO> buscarPorId(Long id) {
        Optional<ClienteSuscrito> clienteSuscrito = clienteSuscritoRepository.findById(id);
        return clienteSuscrito.map(this::convertirADTO);
    }

    // Eliminar un cliente suscrito por su ID
    public void eliminarClienteSuscrito(Long id) {
        clienteSuscritoRepository.deleteById(id);
    }
}