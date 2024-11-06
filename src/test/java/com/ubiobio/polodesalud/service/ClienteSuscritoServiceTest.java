package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import com.ubiobio.polodesalud.service.ClienteSuscritoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ClienteSuscritoServiceTest {

    @Mock
    private ClienteSuscritoRepository clienteSuscritoRepository;

    @InjectMocks
    private ClienteSuscritoService clienteSuscritoService;

   @Test
    void siInvocoListarClientesSuscritosYSiExistenClientesSuscritosDebeRetornarClienteSuscritoDTOList(){
        //Arrange
        List<ClienteSuscritoDTO> resultado;
        List<ClienteSuscrito> clienteSuscritos = getListaClientes();
        when(clienteSuscritoRepository.findAll()).thenReturn(clienteSuscritos);

        //Act
        resultado = clienteSuscritoService.listarTodos();

        //Assert
        assertNotNull(resultado);
        assertEquals(clienteSuscritos.size(),resultado.size());
        assertEquals(clienteSuscritos.get(0).getId(),resultado.get(0).getId());
        assertEquals(clienteSuscritos.get(1).getId(),resultado.get(1).getId());
    }

    private List<ClienteSuscrito> getListaClientes(){
        ClienteSuscrito cliente1 = new ClienteSuscrito();
        cliente1.setNombre("Cliente 1");
        cliente1.setApellido("Apellido 1");
        cliente1.setCorreo("Correo 1");

        ClienteSuscrito cliente2 = new ClienteSuscrito();
        cliente2.setNombre("Cliente 2");
        cliente2.setApellido("Apellido 2");
        cliente2.setCorreo("Correo 2");

        ClienteSuscrito cliente3 = new ClienteSuscrito();
        cliente3.setNombre("Cliente 3");
        cliente3.setApellido("Apellido 3");
        cliente3.setCorreo("Correo 3");

        List<ClienteSuscrito> clientes = new ArrayList<>();
        clientes.add(cliente1);
        clientes.add(cliente2);
        clientes.add(cliente3);

        return clientes;
    }

}
