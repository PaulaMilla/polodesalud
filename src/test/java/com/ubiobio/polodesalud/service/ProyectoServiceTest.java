package com.ubiobio.polodesalud.service;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.model.ProyectoDTO;
import com.ubiobio.polodesalud.model.Proyecto;
import com.ubiobio.polodesalud.repository.CategoriaProyectoRepository;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.repository.ProyectoRepository;
import com.ubiobio.polodesalud.service.ProyectoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class ProyectoServiceTest {
    @Mock
    private ProyectoRepository proyectoRepository;
    @Mock
    private CategoriaProyectoRepository categoriaProyectoRepository;
    @Mock
    private CreadorContenidoRepository creadorContenidoRepository;
    @InjectMocks
    private ProyectoService proyectoService;

    @Test
    void siInvocoListarProyectoYSiExistenProyectoDebeRetornarProyectoDTOList(){
        //Arrange
        List<ProyectoDTO> resultado;
        List<Proyecto> proyectos = getListaProyecto();
        when(proyectoRepository.findAll()).thenReturn(proyectos);

        //Act
        resultado = proyectoService.listarTodos();

        //Assert
        assertNotNull(resultado);
        assertEquals(proyectos.size(),resultado.size());
        assertEquals(proyectos.get(0).getId_proyecto(),resultado.get(0).getId_proyecto());
        assertEquals(proyectos.get(1).getId_proyecto(),resultado.get(1).getId_proyecto());

    }
    private List<Proyecto> getListaProyecto(){
        Proyecto proyecto1 = new Proyecto();
        proyecto1.setTitulo("Titulo 1");
        proyecto1.setEstado("");
        proyecto1.setFc_proyecto("2024-10-28");
        proyecto1.setDescripcion("Descripcion 1");
        proyecto1.setEsborrador("0");
        proyecto1.setDocumento_adjunto("http://www.google.com");
        proyecto1.setDocumento_adjunto("");
        Proyecto proyecto2 = new Proyecto();
        proyecto2.setTitulo("Titulo 2");
        proyecto2.setEstado("");
        proyecto2.setFc_proyecto("2024-10-03");
        proyecto2.setDescripcion("Descripcion 2");
        proyecto2.setEsborrador("0");;
        proyecto2.setDocumento_adjunto("http://www.google.com");
        proyecto2.setDocumento_adjunto("");
        Proyecto proyecto3 = new Proyecto();
        proyecto3.setTitulo("Titulo 3");
        proyecto3.setEstado("");
        proyecto3.setFc_proyecto("2024-09-29");
        proyecto3.setDescripcion("Descripcion 3");
        proyecto3.setEsborrador("0");
        proyecto3.setDocumento_adjunto("http://www.google.com");
        proyecto3.setDocumento_adjunto("");

        List<Proyecto> proyectos = new ArrayList<>();
        proyectos.add(proyecto1);
        proyectos.add(proyecto2);
        proyectos.add(proyecto3);

        return proyectos;
    }


}




