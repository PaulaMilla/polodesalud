package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "noticia")
public class Noticia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_publicacion")
    private Integer idPublicacion;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "contador_visitas")
    private Integer contadorVisitas;
    @Column(name = "fc_noticias")
    private LocalDate fcNoticias;  // Fecha de creación de la noticia
    @Column(name = "descripcion", length = 5000)
    private String descripcion;
    @Column(name = "es_borrador")
    private String esBorrador;
    @Column(name = "enlace")
    private String enlace;
    @Column(name = "documento_adjunto")
    private String documentoAdjunto;

    // Relación muchos a uno con CategoriaNoticias
    @ManyToOne
    @JoinColumn(name = "id_categorian") // Aquí se refiere a la columna en CategoriaNoticias
    private CategoriaNoticia categorian;


    // Relación muchos a uno con CreadorContenido
    @ManyToOne
    @JoinColumn(name = "id_creador") // Aquí se refiere a la columna en CreadorContenido
    private CreadorContenido creadorN;

    // Constructor vacío
    public Noticia() {}

    // Constructor con parámetros
    public Noticia(String titulo, Integer contadorVisitas, LocalDate fcNoticias, String descripcion, String esBorrador, String enlace, String documentoAdjunto, CategoriaNoticia categoria, CreadorContenido creadorN) {
        this.titulo = titulo;
        this.contadorVisitas = contadorVisitas;
        this.fcNoticias = fcNoticias;
        this.descripcion = descripcion;
        this.esBorrador = esBorrador;
        this.enlace = enlace;
        this.documentoAdjunto = documentoAdjunto;
        this.categorian = categoria; // Cambiado para recibir el objeto CategoriaNoticias
        this.creadorN = creadorN;
    }

    // Getters y setters
    public Integer getIdPublicacion() {
        return idPublicacion;
    }

    public void setIdPublicacion(Integer idPublicacion) {
        this.idPublicacion = idPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getContadorVisitas() {
        return contadorVisitas;
    }

    public void setContadorVisitas(Integer contadorVisitas) {
        this.contadorVisitas = contadorVisitas;
    }

    public LocalDate getFcNoticias() {
        return fcNoticias;
    }

    public void setFcNoticias(LocalDate fcNoticias) {
        this.fcNoticias = fcNoticias;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEsBorrador() {
        return esBorrador;
    }

    public void setEsBorrador(String esBorrador) {
        this.esBorrador = esBorrador;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public String getDocumentoAdjunto() {
        return documentoAdjunto;
    }

    public void setDocumentoAdjunto(String documentoAdjunto) {
        this.documentoAdjunto = documentoAdjunto;
    }

    public CategoriaNoticia getCategoria() {
        return categorian;
    }

    public void setCategoria(CategoriaNoticia categoria) {
        this.categorian = categoria;
    }

    public CreadorContenido getCreadorN() {
        return creadorN;
    }

    public void setCreadorN(CreadorContenido creadorN) {
        this.creadorN = creadorN;
    }
}
