package org.example.moldes;

public class Asiento {

    private String fila;
    private Integer numero;
    private Boolean esVIP;
    private Double precio;
    private Boolean disponible;
    private Boolean espacioExtra;
    private Boolean reclinable;
    private Boolean calefaccion;

    public Asiento() {
    }

    public Asiento(String fila, Integer numero, Boolean esVIP, Double precio, Boolean disponible, Boolean espacioExtra, Boolean reclinable, Boolean calefaccion) {
        this.fila = fila;
        this.numero = numero;
        this.esVIP = esVIP;
        this.precio = precio;
        this.disponible = disponible;
        this.espacioExtra = espacioExtra;
        this.reclinable = reclinable;
        this.calefaccion = calefaccion;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Boolean getEsVIP() {
        return esVIP;
    }

    public void setEsVIP(Boolean esVIP) {
        this.esVIP = esVIP;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public Boolean getEspacioExtra() {
        return espacioExtra;
    }

    public void setEspacioExtra(Boolean espacioExtra) {
        this.espacioExtra = espacioExtra;
    }

    public Boolean getReclinable() {
        return reclinable;
    }

    public void setReclinable(Boolean reclinable) {
        this.reclinable = reclinable;
    }

    public Boolean getCalefaccion() {
        return calefaccion;
    }

    public void setCalefaccion(Boolean calefaccion) {
        this.calefaccion = calefaccion;
    }

    @Override
    public String toString() {
        return "Asiento{" +
                "fila='" + fila + '\'' +
                ", numero=" + numero +
                ", esVIP=" + esVIP +
                ", precio=" + precio +
                ", disponible=" + disponible +
                ", espacioExtra=" + espacioExtra +
                ", reclinable=" + reclinable +
                ", calefaccion=" + calefaccion +
                '}';
    }
}
