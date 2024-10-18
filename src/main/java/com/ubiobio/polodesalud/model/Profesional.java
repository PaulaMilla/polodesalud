package com.ubiobio.polodesalud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Profesional {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id_profesional;
    private String nombre;
    private String apellido;
    private String estudios;
    private String institucion_trabajo;
    private String foto_perfil;
    private String correo;
    private Integer nro_telefonico;
    private Integer id_categoriac;
    private Integer id_user;

    public Profesional() {
    }

    public Profesional(Long id_profesional, String nombre, String apellido, String estudios, String institucion_trabajo, String foto_perfil, String correo, Integer nro_telefonico, Integer id_categoriac, Integer id_user) {
        this.id_profesional = id_profesional;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estudios = estudios;
        this.institucion_trabajo = institucion_trabajo;
        this.foto_perfil = foto_perfil;
        this.correo = correo;
        this.nro_telefonico = nro_telefonico;
        this.id_categoriac = id_categoriac;
        this.id_user = id_user;
    }

    public Long getId_profesional() {
        return id_profesional;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEstudios() {
        return estudios;
    }

    public void setEstudios(String estudios) {
        this.estudios = estudios;
    }

    public String getInstitucion_trabajo() {
        return institucion_trabajo;
    }

    public void setInstitucion_trabajo(String institucion_trabajo) {
        this.institucion_trabajo = institucion_trabajo;
    }

    public String getFoto_perfil() {
        return foto_perfil;
    }

    public void setFoto_perfil(String foto_perfil) {
        this.foto_perfil = foto_perfil;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Integer getNro_telefonico() {
        return nro_telefonico;
    }

    public void setNro_telefonico(Integer nro_telefonico) {
        this.nro_telefonico = nro_telefonico;
    }

    public Integer getId_categoriac() {
        return id_categoriac;
    }

    public void setId_categoriac(Integer id_categoriac) {
        this.id_categoriac = id_categoriac;
    }

    public Integer getId_user() {
        return id_user;
    }

    public void setId_user(Integer id_user) {
        this.id_user = id_user;
    }
}
