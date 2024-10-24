package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categoria_noticia")
public class CategoriaNoticia {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_categorian")
    private int id_categorian;
    @Column(name = "nombre")
    private String nombre;
    @Column (name ="descripcion")
    private String descripcion;

    // Relación uno a muchos con Noticias
    @OneToMany(mappedBy = "categorian", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Noticia> noticias;

    // Constructor vacío
    public CategoriaNoticia() {}

    // Constructor con parámetros
    public CategoriaNoticia(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getIdCategorian() {
        return id_categorian;
    }

    public void setIdCategorian(int id_categorian) {
        this.id_categorian = id_categorian;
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

    public List<Noticia> getNoticias() {
        return noticias;
    }

    public void setNoticias(List<Noticia> noticias) {
        this.noticias = noticias;
    }

    @Override
    public String toString() {
        return "CategoriaNoticias{" +
                "id_categorian=" + id_categorian +
                ", nombre='" + nombre + '\'' +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
