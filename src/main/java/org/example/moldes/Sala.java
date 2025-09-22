package org.example.moldes;

import java.time.LocalTime;

public class Sala {

    private Integer numero;
    private Integer capacidad;
    private String tipo;
    private String horaFuncion;
    private String tipoSonido;
    private  Boolean proyeccionTresD;
    private  Boolean wifi;
    private Boolean aireAcondicionado;

    public Sala() {
    }

    public Sala(Integer numero, Integer capacidad, String tipo, String horaFuncion, String tipoSonido, Boolean proyeccionTresD, Boolean wifi, Boolean aireAcondicionado) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.horaFuncion = horaFuncion;
        this.tipoSonido = tipoSonido;
        this.proyeccionTresD = proyeccionTresD;
        this.wifi = wifi;
        this.aireAcondicionado = aireAcondicionado;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getHoraFuncion() {
        return horaFuncion;
    }

    public void setHoraFuncion(String horaFuncion) {
        this.horaFuncion = horaFuncion;
    }

    public String getTipoSonido() {
        return tipoSonido;
    }

    public void setTipoSonido(String tipoSonido) {
        this.tipoSonido = tipoSonido;
    }

    public Boolean getProyeccionTresD() {
        return proyeccionTresD;
    }

    public void setProyeccionTresD(Boolean proyeccionTresD) {
        this.proyeccionTresD = proyeccionTresD;
    }

    public Boolean getWifi() {
        return wifi;
    }

    public void setWifi(Boolean wifi) {
        this.wifi = wifi;
    }

    public Boolean getAireAcondicionado() {
        return aireAcondicionado;
    }

    public void setAireAcondicionado(Boolean aireAcondicionado) {
        this.aireAcondicionado = aireAcondicionado;
    }

    @Override
    public String toString() {
        return "Sala{" +
                "numero=" + numero +
                ", capacidad=" + capacidad +
                ", tipo='" + tipo + '\'' +
                ", horaFuncion='" + horaFuncion + '\'' +
                ", tipoSonido='" + tipoSonido + '\'' +
                ", proyeccionTresD=" + proyeccionTresD +
                ", wifi=" + wifi +
                ", aireAcondicionado=" + aireAcondicionado +
                '}';
    }
}
