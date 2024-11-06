package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.ClienteSuscrito;
import com.ubiobio.polodesalud.model.ClienteSuscritoDTO;
import com.ubiobio.polodesalud.model.CreadorContenido;
import com.ubiobio.polodesalud.repository.ClienteSuscritoRepository;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreadorContenidoServiceTest {

    @Mock
    private CreadorContenidoRepository creadorContenidoRepository;

    @InjectMocks
    private CreadorContenidoService creadorContenidoService;

    @Test
    void ListarCreadorContenidoTest(){
        //Arrange
        List<CreadorContenido> resultado;
        List<CreadorContenido> creadorContenidos = getListaCreadorContenido();
        when(creadorContenidoRepository.findAll()).thenReturn(creadorContenidos);

        //Act
        resultado = creadorContenidoService.getAllCreadores();

        //Assert
        assertNotNull(resultado);
        assertEquals(creadorContenidos.size(),resultado.size());
        assertEquals(creadorContenidos.get(0).getId_user(),resultado.get(0).getId_user());
        assertEquals(creadorContenidos.get(1).getId_user(),resultado.get(1).getId_user());
    }

    @Test
    void ObtenerPorId(){
        Optional<CreadorContenido> resultado;
        CreadorContenido creadorContenido = getCreadorContenido();
        when(creadorContenidoRepository.findById(1)).thenReturn(Optional.of(creadorContenido));

        resultado = creadorContenidoService.getCreadorById(1);

        assertNotNull(resultado);
        assertEquals(creadorContenido.getId_user(),resultado.get().getId_user());
    }

    private List<CreadorContenido> getListaCreadorContenido() {
        CreadorContenido cc1 = new CreadorContenido();
        cc1.setNombre("Creador 1");
        cc1.setContrasena("Contrasena 1");
        cc1.setApellido("Apellido 1");
        cc1.setCorreo("Correo 1");
        CreadorContenido cc2 = new CreadorContenido();
        cc2.setNombre("Creador 2");
        cc2.setContrasena("Contrasena 2");
        cc2.setApellido("Apellido 2");
        cc2.setCorreo("Correo 2");
        CreadorContenido cc3 = new CreadorContenido();
        cc3.setNombre("Creador 3");
        cc3.setContrasena("Contrasena 3");
        cc3.setApellido("Apellido 3");
        cc3.setCorreo("Correo 3");

        List<CreadorContenido> ccs = new ArrayList<>();
        ccs.add(cc1);
        ccs.add(cc2);
        ccs.add(cc3);

        return ccs;
    }

    private CreadorContenido getCreadorContenido(){ return getListaCreadorContenido().get(0); }

}
