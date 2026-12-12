package com.seba1304256.model;

abstract class Estadia {
    private String codigoEstadia;
    private String nombreMascota;
    private String especie;
    private int noches;
    private String fechaIngreso;
    private String estado;
    private String duenio;
    public String getCodigoEstadia() {
        return codigoEstadia;
    }
    public void setCodigoEstadia(String codigoEstadia) {
        this.codigoEstadia = codigoEstadia;
    }
    public String getNombreMascota() {
        return nombreMascota;
    }
    public void setNombreMascota(String nombreMascota) {
        this.nombreMascota = nombreMascota;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public int getNoches() {
        return noches;
    }
    public void setNoches(int noches) {
        this.noches = noches;
    }
    public String getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public String getDuenio() {
        return duenio;
    }
    public void setDuenio(String duenio) {
        this.duenio = duenio;
    }
}
