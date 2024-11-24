package com.ubiobio.polodesalud.model;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.time.LocalDate;

public class ProyectoDTO {
    private Integer id_proyecto;
    private String estado;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fc_proyecto;

    private String descripcion;
    private String titulo;
    private String esborrador;
    private String documento_adjunto;
    private CategoriaProyecto categoria;
    private String enlace;
    private CreadorContenido creadorP;

    public ProyectoDTO() {
    }

    public ProyectoDTO(Integer id_proyecto, String estado, LocalDate fc_proyecto, String descripcion, String titulo, String esborrador, String documento_adjunto, String enlace, CategoriaProyecto categoria, CreadorContenido creadorP) {
        this.id_proyecto = id_proyecto;
        this.estado = estado;
        this.fc_proyecto = fc_proyecto;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.esborrador = esborrador;
        this.documento_adjunto = documento_adjunto;
        this.enlace = enlace;
        this.categoria = categoria;
        this.creadorP = creadorP;
    }


    public Integer getId_proyecto() {
        return id_proyecto;
    }

    public void setId_proyecto(Integer id_proyecto) {
        this.id_proyecto = id_proyecto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFc_proyecto() {
        return fc_proyecto;
    }

    public void setFc_proyecto(LocalDate fc_proyecto) {
        this.fc_proyecto = fc_proyecto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEsborrador() {
        return esborrador;
    }

    public void setEsborrador(String esborrador) {
        this.esborrador = esborrador;
    }

    public String getDocumento_adjunto() {
        return documento_adjunto;
    }

    public void setDocumento_adjunto(String documento_adjunto) {
        this.documento_adjunto = documento_adjunto;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public CategoriaProyecto getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaProyecto categoria) {
        this.categoria = categoria;
    }

    public CreadorContenido getCreadorP() {
        return creadorP;
    }

    public void setCreadorP(CreadorContenido creadorP) {
        this.creadorP = creadorP;
    }
}
