package com.ubiobio.polodesalud.model;
import com.ubiobio.polodesalud.model.CategoriaNoticias;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Noticia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPublicacion;

    private String titulo;
    private Integer contadorVisitas;

    private LocalDate fcNoticias;  // Fecha de creación de la noticia

    @Column(length = 5000)
    private String descripcion;

    private String esBorrador;
    private String enlace;
    private String documentoAdjunto;

    private Integer idCategorian;
    private Integer idUser;

    // Relación muchos a uno con CategoriaNoticias
    @ManyToOne
    @JoinColumn(name = "id_categorian")
    private CategoriaNoticias categoria;

    // Constructor vacío
    public Noticia() {}

    // Constructor con parámetros
    public Noticia(String titulo, Integer contadorVisitas, LocalDate fcNoticias, String descripcion, String esBorrador, String enlace, String documentoAdjunto, Integer idCategorian, Integer idUser) {
        this.titulo = titulo;
        this.contadorVisitas = contadorVisitas;
        this.fcNoticias = fcNoticias;
        this.descripcion = descripcion;
        this.esBorrador = esBorrador;
        this.enlace = enlace;
        this.documentoAdjunto = documentoAdjunto;
        this.idCategorian = idCategorian;
        this.idUser = idUser;
    }

    // Getters y setters
    public Integer getIdPublicacion() {
        return idPublicacion;
    }

    public void setIdPublicacion(Integer idPublicacion) {
        this.idPublicacion = idPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getContadorVisitas() {
        return contadorVisitas;
    }

    public void setContadorVisitas(Integer contadorVisitas) {
        this.contadorVisitas = contadorVisitas;
    }

    public LocalDate getFcNoticias() {
        return fcNoticias;
    }

    public void setFcNoticias(LocalDate fcNoticias) {
        this.fcNoticias = fcNoticias;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEsBorrador() {
        return esBorrador;
    }

    public void setEsBorrador(String esBorrador) {
        this.esBorrador = esBorrador;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public String getDocumentoAdjunto() {
        return documentoAdjunto;
    }

    public void setDocumentoAdjunto(String documentoAdjunto) {
        this.documentoAdjunto = documentoAdjunto;
    }

    public Integer getIdCategorian() {
        return idCategorian;
    }

    public void setIdCategorian(Integer idCategorian) {
        this.idCategorian = idCategorian;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }
}
