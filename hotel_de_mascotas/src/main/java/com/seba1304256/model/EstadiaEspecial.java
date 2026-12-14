package com.seba1304256.model;

import java.time.LocalDate;

public class EstadiaEspecial extends Estadia {
    private boolean requiereMedicacion;
    private int cantidadAdministracionDiarias;
    public EstadiaEspecial(String codigoEstadia, String nombreMascota, String especie, int noches, LocalDate fechaIngreso,
            String estado, Duenio duenio, boolean requiereMedicacion, int cantidadAdministracionDiarias) {
        super(codigoEstadia, nombreMascota, especie, noches, fechaIngreso, estado, duenio);
        this.requiereMedicacion = requiereMedicacion;
        this.cantidadAdministracionDiarias = cantidadAdministracionDiarias;
    }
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

    public double calcularCostoTotal(){
        int administraciones = 0;
        if(requiereMedicacion){
            administraciones = cantidadAdministracionDiarias;
        }
        return getNoches() * (25000 + (administraciones * 3500));
    }
    
    @Override
    public void confirmarEstadia() {
        validarDatos();
        if (cantidadAdministracionDiarias < 0 || cantidadAdministracionDiarias > 4)
            throw new IllegalArgumentException("Las administraciones deben estar entre 0 y 4.");
        if (!requiereMedicacion && cantidadAdministracionDiarias != 0)
            throw new IllegalArgumentException("Sin medicacion, la cantidad debe ser 0.");
    }
}
