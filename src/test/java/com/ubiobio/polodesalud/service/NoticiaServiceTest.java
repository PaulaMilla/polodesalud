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

}
