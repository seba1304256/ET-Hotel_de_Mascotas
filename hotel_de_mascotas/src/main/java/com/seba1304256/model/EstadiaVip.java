package com.seba1304256.model;

public class EstadiaVip extends Estadia{
    String tipoHabitacion;
    boolean alimentacionPremiun;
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

}
