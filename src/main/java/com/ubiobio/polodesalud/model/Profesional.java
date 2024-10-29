package com.ubiobio.polodesalud.model;

import jakarta.persistence.*;

@Entity
public class Profesional {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    @Column(name = "id_profesional")
    private Integer id_profesional;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellido")
    private String apellido;
    @Column(name = "estudios")
    private String estudios;
    @Column(name = "institucion_trabajo")
    private String institucion_trabajo;
    @Column(name = "foto_perfil")
    private String foto_perfil;
    @Column(name = "correo")
    private String correo;
    @Column(name = "nro_telefonico")
    private Integer nro_telefonico;

    // Relación muchos a uno con CategoriaContacto
    @ManyToOne
    @JoinColumn(name = "id_categoriac") // Aquí se refiere a la columna en CategoriaContacto
    private CategoriaContacto categoriaprof;

    // Relación muchos a uno con CreadorContenido
    @ManyToOne
    @JoinColumn(name = "id_creador") // Aquí se refiere a la columna en CreadorContenido
    private CreadorContenido creadorProf;

    public Profesional() {
    }

    public Profesional(Integer id_profesional, String nombre, String apellido, String estudios, String institucion_trabajo, String foto_perfil, String correo, Integer nro_telefonico, CreadorContenido creadorProf, CategoriaContacto categoriaprof) {
        this.id_profesional = id_profesional;
        this.nombre = nombre;
        this.apellido = apellido;
        this.estudios = estudios;
        this.institucion_trabajo = institucion_trabajo;
        this.foto_perfil = foto_perfil;
        this.correo = correo;
        this.nro_telefonico = nro_telefonico;
        this.categoriaprof = categoriaprof;
        this.creadorProf = creadorProf;
    }

    public Integer getId_profesional() {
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

    public CategoriaContacto getCategoriaprof() {
        return categoriaprof;
    }

    public void setCategoriaprof(CategoriaContacto categoriaprof) {
        this.categoriaprof = categoriaprof;
    }

    public CreadorContenido getCreadorProf() {
        return creadorProf;
    }

    public void setCreadorProf(CreadorContenido creadorProf) {
        this.creadorProf = creadorProf;
    }

}
