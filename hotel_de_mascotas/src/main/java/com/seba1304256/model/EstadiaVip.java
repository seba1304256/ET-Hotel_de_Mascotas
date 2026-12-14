package com.seba1304256.model;

import java.time.LocalDate;

public class EstadiaVip extends Estadia{
    private String tipoHabitacion;
    private boolean alimentacionPremiun;
    public EstadiaVip(String codigoEstadia, String nombreMascota, String especie, int noches, LocalDate fechaIngreso,
            String estado, Duenio duenio, String tipoHabitacion, boolean alimentacionPremiun) {
        super(codigoEstadia, nombreMascota, especie, noches, fechaIngreso, estado, duenio);
        this.tipoHabitacion = tipoHabitacion;
        this.alimentacionPremiun = alimentacionPremiun;
    }
    public String getTipoHabitacion() {
        return tipoHabitacion;
    }
    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }
    public boolean isAlimentacionPremiun() {
        return alimentacionPremiun;
    }
    public void setAlimentacionPremiun(boolean alimentacionPremiun) {
        this.alimentacionPremiun = alimentacionPremiun;
    }
    public double calcularCostoTotal(){
        double recargoHabitacion = 0;
        if ("Suite".equalsIgnoreCase(tipoHabitacion)){
            recargoHabitacion = 12000;
        }

        double recargoAlimentacion = 0;
        if(alimentacionPremiun){
            recargoAlimentacion=5000; 
        }
        return getNoches()*(30000 + recargoHabitacion + recargoAlimentacion);
    }

       
    @Override
    public void confirmarEstadia() {
        validarDatos();
        if (!"Individual".equals(tipoHabitacion) && !"Suite".equals(tipoHabitacion))
            throw new IllegalArgumentException("La habitacion debe ser Individual o Suite.");
    }
}
