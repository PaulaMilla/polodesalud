package com.ubiobio.polodesalud.service;

import com.ubiobio.polodesalud.model.CategoriaNoticia;
import com.ubiobio.polodesalud.model.Noticia;
import com.ubiobio.polodesalud.repository.CategoriaNoticiaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoriaNoticiaServiceTest {

    @Mock
    private CategoriaNoticiaRepository categoriaNoticiaRepository;
    @InjectMocks
    private CategoriaNoticiaService categoriaNoticiaService;

    @Test
    void ListarCategoriaNoticiaTest(){
        //Arrange
        List<CategoriaNoticia> resultado;
        List<CategoriaNoticia> categoriaNoticias = getListaCategoriaNoticia();
        when(categoriaNoticiaRepository.findAll()).thenReturn(categoriaNoticias);

        //Act
        resultado = categoriaNoticiaService.obtenerTodas();

        //Assert
        assertNotNull(resultado);
        assertEquals(categoriaNoticias.size(),resultado.size());
        assertEquals(categoriaNoticias.get(0).getIdCategorian(),resultado.get(0).getIdCategorian());
        assertEquals(categoriaNoticias.get(1).getIdCategorian(),resultado.get(1).getIdCategorian());
    }

    private List<CategoriaNoticia> getListaCategoriaNoticia() {
        CategoriaNoticia cc1 = new CategoriaNoticia();
        cc1.setNombre("Creador 1");
        cc1.setDescripcion("Descripcion 1");
        CategoriaNoticia cc2 = new CategoriaNoticia();
        cc2.setNombre("Creador 2");
        cc2.setDescripcion("Descripcion 2");
        CategoriaNoticia cc3 = new CategoriaNoticia();
        cc3.setNombre("Creador 3");
        cc3.setDescripcion("Descripcion 3");
        List<CategoriaNoticia> listaCategoriaNoticia = new ArrayList<>();
        listaCategoriaNoticia.add(cc1);
        listaCategoriaNoticia.add(cc2);
        listaCategoriaNoticia.add(cc3);

        return listaCategoriaNoticia;
    }

    @Test
    void ObtenerPorId(){
        Optional<CategoriaNoticia> resultado;
        CategoriaNoticia categoriaNoticia = getCategoriaNoticia();
        when(categoriaNoticiaRepository.findById(1)).thenReturn(Optional.of(categoriaNoticia));

        resultado = categoriaNoticiaRepository.findById(1);

        assertNotNull(resultado);
        assertEquals(categoriaNoticia.getIdCategorian(),resultado.get().getIdCategorian());
    }

    private CategoriaNoticia getCategoriaNoticia(){
        CategoriaNoticia categoriaNoticia = new CategoriaNoticia();
        categoriaNoticia.setIdCategorian(1);
        categoriaNoticia.setDescripcion("descripcion");
        categoriaNoticia.setNombre("Salud");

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

        categoriaNoticia.setNoticias(noticias);

        return categoriaNoticia;
    }
}