package com.ubiobio.polodesalud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ClienteSuscrito {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Integer id_user;
    private String nombre;
    private String apellido;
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

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}