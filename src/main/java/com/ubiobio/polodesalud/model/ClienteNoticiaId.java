package com.ubiobio.polodesalud.model;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ClienteNoticiaId implements Serializable {

    private int id_user;
    private int id_publicacion;

    // Constructor vacío
    public ClienteNoticiaId() {}

    // Constructor con parámetros
    public ClienteNoticiaId(int id_user, int id_publicacion) {
        this.id_user = id_user;
        this.id_publicacion = id_publicacion;
    }

    // Getters y Setters
    public int getIdUser() {
        return id_user;
    }

    public void setIdUser(int id_user) {
        this.id_user = id_user;
    }

    public int getIdPublicacion() {
        return id_publicacion;
    }

    public void setIdPublicacion(int id_publicacion) {
        this.id_publicacion = id_publicacion;
    }

    // equals y hashCode para garantizar la comparación correcta de claves compuestas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClienteNoticiaId that = (ClienteNoticiaId) o;
        return id_user == that.id_user && id_publicacion == that.id_publicacion;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_user, id_publicacion);
    }
}

