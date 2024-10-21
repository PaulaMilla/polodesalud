package com.ubiobio.polodesalud.model;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.Date;

@Entity
public class Recibe {

    @EmbeddedId
    private ClienteNoticiaId id; // Clave compuesta

    private Date fecha_recibo;


    // Constructor vacío
    public Recibe() {}

    // Constructor con parámetros
    public Recibe(ClienteNoticiaId id, Date fecha_recibo) {
        this.id = id;
        this.fecha_recibo = fecha_recibo;
    }

    // Getters y Setters
    public ClienteNoticiaId getId() {
        return id;
    }

    public void setId(ClienteNoticiaId id) {
        this.id = id;
    }

    public Date getFechaRecibo() {
        return fecha_recibo;
    }

    public void setFechaRecibo(Date fecha_recibo) {
        this.fecha_recibo = fecha_recibo;
    }

    @Override
    public String toString() {
        return "Recibe{" +
                "id_user=" + id.getIdUser() +
                ", id_publicacion=" + id.getIdPublicacion() +
                ", fecha_recibo=" + fecha_recibo +
                '}';
    }
}

