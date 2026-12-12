package com.seba1304256.model;

public class EstadiaEspecial extends Estadia {
    private boolean requiereMedicacion;
    private int cantidadAdministracionDiarias;
    public boolean isRequiereMedicacion() {
        return requiereMedicacion;
    }
    public void setRequiereMedicacion(boolean requiereMedicacion) {
        this.requiereMedicacion = requiereMedicacion;
    }
    public int getCantidadAdministracionDiarias() {
        return cantidadAdministracionDiarias;
    }
    public void setCantidadAdministracionDiarias(int cantidadAdministracionDiarias) {
        this.cantidadAdministracionDiarias = cantidadAdministracionDiarias;
    }
}
