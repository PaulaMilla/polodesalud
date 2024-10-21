package com.ubiobio.polodesalud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CreadorContenido {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id_user;
    private String nombre;
    private String apellido;
    private String correo;
    private String contrasena;

    public CreadorContenido() {
    }

    public CreadorContenido(Long id_user, String nombre, String apellido, String correo, String contrasena) {
        this.id_user = id_user;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    public Long getId_user() {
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

    public void setId_user(Long id_user) {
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