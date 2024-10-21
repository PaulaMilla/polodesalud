package com.ubiobio.polodesalud.model;

public class ClienteSuscritoDTO {
    private Integer id_user;
    private String nombre;
    private String apellido;
    private String correo;

    public ClienteSuscritoDTO() {}

    public ClienteSuscritoDTO(Integer id, String nombre, String apellido, String correo) {
        this.id_user = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }

    public Integer getId() {
        return id_user;
    }

    public void setId(Integer id) {
        this.id_user = id;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}