package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ClienteSuscrito {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer id_user;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellido")
    private String apellido;
    @Column(name = "correo")
    private String correo;

    public ClienteSuscrito() {}


    public ClienteSuscrito(String nombre,String apellido,String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }

    @Override
    public String toString() {
        return String.format(
                "Customer[id=%d, firstName='%s']",
                id_user, nombre);
    }

    public String getFirstName() {
        return nombre;
    }

    public Integer getId() {
        return id_user;
    }


    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido){
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}