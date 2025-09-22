package org.example.moldes;

import java.time.LocalDate;

public class Cliente {

    private  String nombre;
    private  Integer documento;
    private  Integer telefono;
    private  String correo;
    private String direccion;
    private LocalDate fechadeCumpleaños;
    private  String generoPreferido;
    private  String idiomaPreferido;

    public Cliente() {
    }

    public Cliente(String nombre, Integer documento, Integer telefono, String correo, String direccion, LocalDate fechadeCumpleaños, String generoPreferido, String idiomaPreferido) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.fechadeCumpleaños = fechadeCumpleaños;
        this.generoPreferido = generoPreferido;
        this.idiomaPreferido = idiomaPreferido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getDocumento() {
        return documento;
    }

    public void setDocumento(Integer documento) {
        this.documento = documento;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechadeCumpleaños() {
        return fechadeCumpleaños;
    }

    public void setFechadeCumpleaños(LocalDate fechadeCumpleaños) {
        this.fechadeCumpleaños = fechadeCumpleaños;
    }

    public String getGeneroPreferido() {
        return generoPreferido;
    }

    public void setGeneroPreferido(String generoPreferido) {
        this.generoPreferido = generoPreferido;
    }

    public String getIdiomaPreferido() {
        return idiomaPreferido;
    }

    public void setIdiomaPreferido(String idiomaPreferido) {
        this.idiomaPreferido = idiomaPreferido;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", documento=" + documento +
                ", telefono=" + telefono +
                ", correo='" + correo + '\'' +
                ", direccion='" + direccion + '\'' +
                ", fechadeCumpleaños=" + fechadeCumpleaños +
                ", generoPreferido='" + generoPreferido + '\'' +
                ", idiomaPreferido='" + idiomaPreferido + '\'' +
                '}';
    }
}
