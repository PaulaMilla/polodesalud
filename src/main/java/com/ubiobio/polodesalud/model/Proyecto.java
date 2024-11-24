package com.ubiobio.polodesalud.model;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Proyecto {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name = "id_proyecto")
    private Integer id_proyecto;
    @Column(name = "estado")
    private String estado;
    @Column(name = "fc_proyecto")
    private LocalDate fc_proyecto;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "esborrador")
    private String esborrador;
    @Column(name = "documento_adjunto")
    private String documento_adjunto;
    @Column(name = "enlace")
    private String enlace;

    public Proyecto() {}

    // Relación muchos a uno con CategoriaProyecto
    @ManyToOne
    @JoinColumn(name = "id_categoriap") // Aquí se refiere a la columna en CategoriaProyecto
    private CategoriaProyecto categoria;

    // Relación muchos a uno con CreadorContenido
    @ManyToOne
    @JoinColumn(name = "id_creador") // Aquí se refiere a la columna en CreadorContenido
    private CreadorContenido creadorP;

    public Proyecto(String estado, LocalDate fc_proyecto, String descripcion, String titulo, String esborrador, String documento_adjunto, String enlace, CategoriaProyecto categoria,CreadorContenido creadorP) {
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

    // Getters and Setters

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

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public CreadorContenido getCreadorP() {
        return creadorP;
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

    public void setCreadorP(CreadorContenido creadorP) { this.creadorP = creadorP; }

    }

