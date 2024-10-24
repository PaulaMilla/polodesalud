package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "categoria_contacto")
public class CategoriaContacto {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_categoriac")
    private Integer id_categoriac;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "nombre")
    private String nombre;


    // Relación uno a muchos con Proyectos
    @OneToMany(mappedBy = "categoriaprof", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Profesional> profesionales;


    // Constructor vacío
    public CategoriaContacto() {}

    // Constructor con parámetros
    public CategoriaContacto(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y setters
    public Integer getId() {
        return id_categoriac;
    }

    public void setId(Integer id) {
        this.id_categoriac = id;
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

    public List<Profesional> getProyectos() {
        return profesionales;
    }

    public void setProyectos(List<Profesional> profesionales) {
        this.profesionales = profesionales;
    }

}