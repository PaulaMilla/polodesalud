package com.ubiobio.polodesalud.model;

import java.util.Date;

public class RecibeDTO {
    private ClienteNoticiaId id; // Clave compuesta
    private Date fecha_recibo;

    public RecibeDTO() {
    }

    public RecibeDTO(ClienteNoticiaId id, Date fecha_recibo) {
        this.id = id;
        this.fecha_recibo = fecha_recibo;
    }
    public ClienteNoticiaId getId() {
        return id;
    }

    public void setId(ClienteNoticiaId id) {
        this.id = id;
    }

    public Date getFecha_recibo() {
        return fecha_recibo;
    }

    public void setFecha_recibo(Date fecha_recibo) {
        this.fecha_recibo = fecha_recibo;
    }
}
