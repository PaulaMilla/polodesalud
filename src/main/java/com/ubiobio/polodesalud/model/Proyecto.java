package com.ubiobio.polodesalud.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Proyecto {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id_proyecto;
    private String estado;
    private String fc_proyecto;
    private String descripcion;
    private String titulo;
    private int id_creador;
    private String esborrador;
    private String documento_adjunto;
    private int id_categoriap;
    private int id_user;

    public Proyecto() {}

    public Proyecto(String estado, String fc_proyecto, String descripcion, String titulo, int id_creador, String esborrador, String documento_adjunto, int id_categoriap, int id_user) {
        this.estado = estado;
        this.fc_proyecto = fc_proyecto;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.id_creador = id_creador;
        this.esborrador = esborrador;
        this.documento_adjunto = documento_adjunto;
        this.id_categoriap = id_categoriap;
        this.id_user = id_user;
    }

    // Getters and Setters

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

    public int getId_creador() {
        return id_creador;
    }

    public void setId_creador(int id_creador) {
        this.id_creador = id_creador;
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

    public int getId_categoriap() {
        return id_categoriap;
    }

    public void setId_categoriap(int id_categoriap) {
        this.id_categoriap = id_categoriap;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

}
