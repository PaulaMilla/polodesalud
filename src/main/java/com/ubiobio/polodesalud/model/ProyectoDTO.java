package com.ubiobio.polodesalud.model;

import java.time.LocalDate;

public class ProyectoDTO {
    private Long id_proyecto;
    private String estado;
    private String fc_proyecto;
    private String descripcion;
    private String titulo;
    private String esborrador;
    private String documento_adjunto;
    private CategoriaProyecto categoria;
    private CreadorContenido creadorP;

    public ProyectoDTO(int i, String estado, LocalDate now, String descripciónDePrueba, String wa, String url, String documentoAdjunto, Object categoria, Object creadorP) {
    }

    public ProyectoDTO(Long id_proyecto, String estado, String fc_proyecto, String descripcion, String titulo, String esborrador, String documento_adjunto, CategoriaProyecto categoria, CreadorContenido creadorP) {
        this.id_proyecto = id_proyecto;
        this.estado = estado;
        this.fc_proyecto = fc_proyecto;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.esborrador = esborrador;
        this.documento_adjunto = documento_adjunto;
        this.categoria = categoria;
        this.creadorP = creadorP;
    }

    public Long getId_proyecto() {
        return id_proyecto;
    }

    public void setId_proyecto(Long id_proyecto) {
        this.id_proyecto = id_proyecto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFc_proyecto() {
        return fc_proyecto;
    }

    public void setFc_proyecto(String fc_proyecto) {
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
