package com.ubiobio.polodesalud.model;

public class ProfesionalDTO {
    private String nombre;
    private String apellido;
    private String estudios;
    private String correo;
    private String institucionTrabajo;
    private String fotoPerfil;
    private Integer nroTelefonico;
    private Integer idProfesional;
    CategoriaContacto categoriaP;
    CreadorContenido creadorP;

    public ProfesionalDTO(){}

    public ProfesionalDTO(String nombre, String apellido, String estudios, String correo, String institucion, String foto, Integer nro, Integer idProf, CategoriaContacto categoriaP, CreadorContenido creadorP){
        this.nombre = nombre;
        this.apellido = apellido;
        this.estudios = estudios;
        this.correo = correo;
        this.institucionTrabajo =  institucion;
        this.fotoPerfil = foto;
        this.nroTelefonico = nro;
        this.idProfesional = idProf;
        this.categoriaP = categoriaP;
        this.creadorP = creadorP;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getInstitucionTrabajo() {
        return institucionTrabajo;
    }

    public void setInstitucionTrabajo(String institucionTrabajo) {
        this.institucionTrabajo = institucionTrabajo;
    }

    public String getFotoPerfil() {
        return fotoPerfil;
    }

    public void setFotoPerfil(String fotoPerfil) {
        this.fotoPerfil = fotoPerfil;
    }

    public Integer getNroTelefonico() {
        return nroTelefonico;
    }

    public void setNroTelefonico(Integer nroTelefonico) {
        this.nroTelefonico = nroTelefonico;
    }

    public Integer getIdProfesional() {
        return idProfesional;
    }

    public void setIdProfesional(Integer idProfesional) {
        this.idProfesional = idProfesional;
    }

    public CategoriaContacto getCategoriaP() {
        return categoriaP;
    }

    public void setCategoriaP(CategoriaContacto categoriaP) {
        this.categoriaP = categoriaP;
    }

    public CreadorContenido getCreadorP() {
        return creadorP;
    }

    public void setCreadorP(CreadorContenido creadorP) {
        this.creadorP = creadorP;
    }


}







