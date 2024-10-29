package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import com.ubiobio.polodesalud.service.ClienteSuscritoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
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

  /*  @Test
    void siInvocoListarClientesYSiExistenClientesDebeRetornarClienteSuscritoDTOList(){
        //Arrange
        List<NoticiaDTO> resultado;
        List<Noticia> noticias = getListaNoticia();
        when(noticiaRepository.findAll()).thenReturn(noticias);

        //Act
        resultado = noticiaService.listarTodas();

        //Assert
        assertNotNull(resultado);
        assertEquals(noticias.size(),resultado.size());
        assertEquals(noticias.get(0).getIdPublicacion(),resultado.get(0).getIdPublicacion());
        assertEquals(noticias.get(1).getIdPublicacion(),resultado.get(1).getIdPublicacion());
    }

   */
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
