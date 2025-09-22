package org.example.moldes;

import java.time.LocalDate;

public class Pelicula {

    private  String tituo;
    private  String genero;
    private  Integer duracion;
    private LocalDate fechaEstreno;
    private  String sipnosis;
    private  String clasificacion;
    private  String idiomaOriginal;
    private  String formato;

    public Pelicula() {
    }

    public Pelicula(String tituo, String genero, Integer duracion, LocalDate fechaEstreno, String sipnosis, String clasificacion, String idiomaOriginal, String formato) {
        this.tituo = tituo;
        this.genero = genero;
        this.duracion = duracion;
        this.fechaEstreno = fechaEstreno;
        this.sipnosis = sipnosis;
        this.clasificacion = clasificacion;
        this.idiomaOriginal = idiomaOriginal;
        this.formato = formato;
    }

    public String getTituo() {
        return tituo;
    }

    public void setTituo(String tituo) {
        this.tituo = tituo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public String getSipnosis() {
        return sipnosis;
    }

    public void setSipnosis(String sipnosis) {
        this.sipnosis = sipnosis;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getIdiomaOriginal() {
        return idiomaOriginal;
    }

    public void setIdiomaOriginal(String idiomaOriginal) {
        this.idiomaOriginal = idiomaOriginal;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "tituo='" + tituo + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion=" + duracion +
                ", fechaEstreno=" + fechaEstreno +
                ", sipnosis='" + sipnosis + '\'' +
                ", clasificacion='" + clasificacion + '\'' +
                ", idiomaOriginal='" + idiomaOriginal + '\'' +
                ", formato='" + formato + '\'' +
                '}';
    }
}
