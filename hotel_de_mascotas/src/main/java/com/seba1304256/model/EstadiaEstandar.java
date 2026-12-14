package com.seba1304256.model;

import java.time.LocalDate;

public class EstadiaEstandar extends Estadia {
    private boolean incluyePaseos;
    private int cantidadPaseosDiarios;
    public EstadiaEstandar(String codigoEstadia, String nombreMascota, String especie, int noches, LocalDate fechaIngreso,
            String estado, Duenio duenio, boolean incluyePaseos, int cantidadPaseosDiarios) {
        super(codigoEstadia, nombreMascota, especie, noches, fechaIngreso, estado, duenio);
        this.incluyePaseos = incluyePaseos;
        this.cantidadPaseosDiarios = cantidadPaseosDiarios;
    }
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
    public double calcularCostoTotal(){
       int paseos = 0;
       if(incluyePaseos){
        paseos = cantidadPaseosDiarios;
       }
       return getNoches()*(18000 + (paseos * 2000));
    }

    
    @Override
    public void confirmarEstadia() {
        validarDatos();
        if (cantidadPaseosDiarios < 0 || cantidadPaseosDiarios > 3)
            throw new IllegalArgumentException("Los paseos deben estar entre 0 y 3.");
        if (!incluyePaseos && cantidadPaseosDiarios != 0)
            throw new IllegalArgumentException("Sin paseos, la cantidad debe ser 0.");
    }
}
