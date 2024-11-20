package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class CreadorContenido {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name = "id_creador")
    private Integer id_user;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "contrasena")
    private String contrasena;
    @Column(name = "apellido")
    private String apellido;
    @Column(name = "correo_electronico")
    private String correo;


    public CreadorContenido() {
    }

    // Relación uno a muchos con Proyectos
    @OneToMany(mappedBy = "creadorP", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Proyecto> proyectos;

    // Relación uno a muchos con Noticias
    @OneToMany(mappedBy = "creadorN", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Noticia> noticias;

    // Relación uno a muchos con Noticias
    @OneToMany(mappedBy = "creadorProf", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Profesional> profesionales;


    public CreadorContenido(Integer id_user, String nombre, String apellido, String correo, String contrasena) {
        this.id_user = id_user;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public Integer getId_user() {
        return id_user;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}