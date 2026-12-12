package com.seba1304256.model;

import java.time.LocalDate;

public abstract class Estadia {
    private String codigoEstadia;
    private String nombreMascota;
    private String especie;
    private int noches;
    private LocalDate fechaIngreso;
    private String estado;
    private Duenio duenio;
    public Estadia(String codigoEstadia, String nombreMascota, String especie, int noches, LocalDate fechaIngreso,
            String estado, Duenio duenio) {
        this.codigoEstadia = codigoEstadia;
        this.nombreMascota = nombreMascota;
        this.especie = especie;
        this.noches = noches;
        this.fechaIngreso = fechaIngreso;
        this.estado = estado;
        this.duenio = duenio;
    }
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
    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }
    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
    public Duenio getDuenio() {
        return duenio;
    }
    public void setDuenio(Duenio duenio) {
        this.duenio = duenio;
    }
    public abstract double calcularCostoTotal();



}
