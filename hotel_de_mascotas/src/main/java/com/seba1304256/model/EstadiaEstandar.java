package com.seba1304256.model;

public class EstadiaEstandar extends Estadia {
    private boolean incluyePaseos;
    private int cantidadPaseosDiarios;
    public boolean isIncluyePaseos() {
        return incluyePaseos;
    }
    public void setIncluyePaseos(boolean incluyePaseos) {
        this.incluyePaseos = incluyePaseos;
    }
    public int getCantidadPaseosDiarios() {
        return cantidadPaseosDiarios;
    }
    public void setCantidadPaseosDiarios(int cantidadPaseosDiarios) {
        this.cantidadPaseosDiarios = cantidadPaseosDiarios;
    }

}
