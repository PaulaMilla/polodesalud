package com.ubiobio.polodesalud.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class NoticiaDTO {
    private Integer idPublicacion;
    private String titulo;
    private Integer contadorVisitas;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fcNoticias;  // Fecha de creación de la noticia

    private String descripcion;
    private String esBorrador;
    private String enlace;
    private String documentoAdjunto;
    private CreadorContenido creadorN;
    private CategoriaNoticia categoria; // Campo agregado para la categoría

    // Constructor vacío
    public NoticiaDTO() {}

    // Constructor con parámetros
    public NoticiaDTO(String titulo, Integer contadorVisitas, LocalDate fcNoticias, String descripcion, String esBorrador, String enlace, String documentoAdjunto, CreadorContenido creadorN, CategoriaNoticia categoria) {
        this.titulo = titulo;
        this.contadorVisitas = contadorVisitas;
        this.fcNoticias = fcNoticias;
        this.descripcion = descripcion;
        this.esBorrador = esBorrador;
        this.enlace = enlace;
        this.documentoAdjunto = documentoAdjunto;
        this.creadorN = creadorN;
        this.categoria = categoria; // Inicialización del campo categoría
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

    public CreadorContenido getCreadorN() {
        return creadorN;
    }

    public void setIdUser(CreadorContenido creadorN) {
        this.creadorN = creadorN;
    }

    public CategoriaNoticia getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaNoticia categoria) {
        this.categoria = categoria;
    }

    public void setCreadorN(CreadorContenido creador) {
        this.creadorN = creador;
    }
}
