package com.ubiobio.polodesalud.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


public class CategoriaProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id_categoriap;
    private String nombre;
    private String descripcion;


    public CategoriaProyecto() {}


    public CategoriaProyecto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }


    public int getIdCategoriap() {
        return id_categoriap;
    }

    public void setIdCategoriap(int id_categoriap) {
        this.id_categoriap = id_categoriap;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
