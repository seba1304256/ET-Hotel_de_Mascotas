package com.seba1304256.model;

public class Duenio {
   private String rut;
   private String nombreCompleto;
   private String telefono;
   private String correo;

    public Duenio(String rut, String nombreCompleto, String telefono, String correo) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.correo = correo;
    }
   
    public void validar() {
        if (!rutValido(rut))
            throw new IllegalArgumentException("RUT invalido. Formato XX.XXX.XXX-X con digito verificador correcto.");
        if (nombreCompleto == null || nombreCompleto.trim().length() < 5 || nombreCompleto.trim().length() > 70)
            throw new IllegalArgumentException("El nombre debe tener entre 5 y 70 caracteres.");
        if (telefono == null || !telefono.matches("\\d{9}"))
            throw new IllegalArgumentException("El telefono debe tener exactamente 9 digitos.");
        if (correo == null || !correo.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$"))
            throw new IllegalArgumentException("Correo electronico invalido.");
    }

    public static boolean rutValido(String rut) {
        if (rut == null || !rut.matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dK]")) return false;
        String cuerpo = rut.substring(0, rut.indexOf('-')).replace(".", "");
        int suma = 0, factor = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * factor;
            factor = factor == 7 ? 2 : factor + 1;
        }
        int resto = 11 - suma % 11;
        String dv = resto == 11 ? "0" : resto == 10 ? "K" : String.valueOf(resto);
        return rut.endsWith(dv);
    }

    public String getRut() { return rut; }
    public void setRut(String rut) { this.rut = rut; }
    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    @Override
    public String toString() { return nombreCompleto + " (" + rut + ")"; }
}
    




