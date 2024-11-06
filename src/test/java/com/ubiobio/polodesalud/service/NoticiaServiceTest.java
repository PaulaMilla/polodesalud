package com.ubiobio.polodesalud.service;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.model.NoticiaDTO;
import com.ubiobio.polodesalud.repository.CategoriaNoticiaRepository;
import com.ubiobio.polodesalud.repository.CreadorContenidoRepository;
import com.ubiobio.polodesalud.repository.NoticiaRepository;
import com.ubiobio.polodesalud.service.NoticiaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class NoticiaServiceTest {
    @Mock
    private NoticiaRepository noticiaRepository;
    @Mock
    private CategoriaNoticiaRepository categoriaNoticiaRepository;
    @Mock
    private CreadorContenidoRepository creadorContenidoRepository;
    @InjectMocks
    private NoticiaService noticiaService;


    @Test
    void siInvocoListarNoticiasYSiExistenNoticiasDebeRetornarNoticiaDTOList(){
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


    private List<Noticia> getListaNoticia(){
        Noticia noticia1 = new Noticia();
        noticia1.setTitulo("Titulo 1");
        noticia1.setContadorVisitas(10);
        noticia1.setFcNoticias(LocalDate.parse("2024-10-28"));
        noticia1.setDescripcion("Descripcion 1");
        noticia1.setEsBorrador("0");
        noticia1.setEnlace("http://www.google.com");
        noticia1.setDocumentoAdjunto("");
        Noticia noticia2 = new Noticia();
        noticia2.setTitulo("Titulo 2");
        noticia2.setContadorVisitas(10);
        noticia2.setFcNoticias(LocalDate.parse("2024-10-28"));
        noticia2.setDescripcion("Descripcion 2");
        noticia2.setEsBorrador("0");
        noticia2.setEnlace("http://www.google.com");
        noticia2.setDocumentoAdjunto("");
        Noticia noticia3 = new Noticia();
        noticia3.setTitulo("Titulo 3");
        noticia3.setContadorVisitas(10);
        noticia3.setFcNoticias(LocalDate.parse("2024-10-28"));
        noticia3.setDescripcion("Descripcion 3");
        noticia3.setEsBorrador("0");
        noticia3.setEnlace("http://www.google.com");
        noticia3.setDocumentoAdjunto("");

        List<Noticia> noticias = new ArrayList<>();
        noticias.add(noticia1);
        noticias.add(noticia2);
        noticias.add(noticia3);

        return noticias;
    }

    @Test
    void testAgregarNoticia() {
        // Configuración de los datos de prueba
        NoticiaDTO noticiaDTO = new NoticiaDTO(
                "Título de prueba",
                0,
                LocalDate.now(),
                "Descripción de prueba",
                "no",
                "http://enlace.com",
                "documento.pdf",
                null,
                null
        );

        Noticia noticia = new Noticia(
                noticiaDTO.getTitulo(),
                noticiaDTO.getContadorVisitas(),
                noticiaDTO.getFcNoticias(),
                noticiaDTO.getDescripcion(),
                noticiaDTO.getEsBorrador(),
                noticiaDTO.getEnlace(),
                noticiaDTO.getDocumentoAdjunto(),
                noticiaDTO.getCategoria(),
                noticiaDTO.getCreadorN()
        );

        // Configurar el comportamiento del mock
        when(noticiaRepository.save(any(Noticia.class))).thenReturn(noticia);

        // Llamada al metodo
        NoticiaDTO resultado = noticiaService.agregarNoticia(noticiaDTO);

        // Verificaciones
        assertEquals(noticiaDTO.getTitulo(), resultado.getTitulo());
        assertEquals(noticiaDTO.getDescripcion(), resultado.getDescripcion());
        assertEquals(noticiaDTO.getEnlace(), resultado.getEnlace());
        assertEquals(noticiaDTO.getDocumentoAdjunto(), resultado.getDocumentoAdjunto());
    }

    @Test
    void testOrdenarNoticias() {
        // Crear instancias de Noticia con diferentes fechas
        Noticia noticia1 = new Noticia(
                "Título A",
                10,
                LocalDate.of(2023, 1, 10),
                "Descripción A",
                "no",
                "http://enlaceA.com",
                "documentoA.pdf",
                null,
                null
        );

        Noticia noticia2 = new Noticia(
                "Título B",
                20,
                LocalDate.of(2023, 2, 15),
                "Descripción B",
                "no",
                "http://enlaceB.com",
                "documentoB.pdf",
                null,
                null
        );

        Noticia noticia3 = new Noticia(
                "Título C",
                5,
                LocalDate.of(2023, 3, 20),
                "Descripción C",
                "false",
                "http://enlaceC.com",
                "documentoC.pdf",
                null,
                null
        );

        // Supongamos que listarPorOrden devuelve las noticias ordenadas por fecha descendente
        List<Noticia> noticiasOrdenadas = Arrays.asList(noticia3, noticia2, noticia1);

        // Configurar el comportamiento del mock
        when(noticiaRepository.listarPorOrden()).thenReturn(noticiasOrdenadas);

        // Llamada al metodo a probar
        List<NoticiaDTO> resultado = noticiaService.ordenarNoticias();

        // Verificaciones
        assertEquals(3, resultado.size());

        // Verificar que las noticias están en el orden esperado
        assertEquals("Título C", resultado.get(0).getTitulo());
        assertEquals("Título B", resultado.get(1).getTitulo());
        assertEquals("Título A", resultado.get(2).getTitulo());

        // Verificar que el metodo listarPorOrden fue llamado una vez
        verify(noticiaRepository, times(1)).listarPorOrden();
    }

}
