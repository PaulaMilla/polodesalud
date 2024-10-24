package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "categoria_proyecto")
public class CategoriaProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_categoriap")
    private Integer id_categoriap;
    @Column(name ="nombre")
    private String nombre;
    @Column(name = "descripcion")
    private String descripcion;

    // Relación uno a muchos con Proyectos
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Proyecto> proyectos;


    // Constructor vacío
    public CategoriaProyecto() {}

    // Constructor con parámetros
    public CategoriaProyecto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y setters
    public Integer getId() {
        return id_categoriap;
    }

    public void setId(Integer id) {
        this.id_categoriap = id;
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

    public List<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(List<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }

}
