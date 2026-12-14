package com.seba1304256.controller;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import com.seba1304256.dao.DuenioDAO;
import com.seba1304256.dao.EstadiaDAO;
import com.seba1304256.model.Duenio;
import com.seba1304256.model.Estadia;

public class HotelController {

    private final DuenioDAO duenioDAO = new DuenioDAO();
    private final EstadiaDAO estadiaDAO = new EstadiaDAO();

    public List<Duenio> duenios() throws SQLException {
        return duenioDAO.listarTodos();
    }
    
    public List<Estadia> estadias() throws SQLException {
        return estadiaDAO.listartodo();
        
    }
    
    public void registrarDuenio (Duenio d) throws SQLException {
        d.validar();
        if (duenioDAO.buscarPorRut(d.getRut()) != null) throw new IllegalArgumentException("Ya existe un duenio con ese rut");
        duenioDAO.insertar(d);
    }
    
    public void registrar(Estadia e) throws SQLException {
        validar(e);
        estadiaDAO.insertar(e);
    }

    private void validar(Estadia e) {
        String mascota = e.getNombreMascota();
        if(mascota.length() < 2 || mascota.length() > 30)
            throw new IllegalArgumentException("La mascota debe tener entre 2 y 30 caracteres.");
        if (e.getDuenio() == null )
            throw new IllegalArgumentException("Debe seleccionar un duenio.");
        if (e.getFechaIngreso() == null ||e.getFechaIngreso().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de ingreso debe ser hoy o futura.");
    }

     public void avanzarEstado(Estadia e) throws SQLException {
        if ("Registrada".equals(e.getEstado())){
            e.confirmarEstadia();
        }
        String siguiente = switch (e.getEstado()) {
            case "Registrada" -> "Confirmada";
            case "Confirmada" -> "En alojamiento";
            case "En alojamiento" -> "Finalizada";
            default -> throw new IllegalStateException("La estadia esta Finalizada y bloqueada.");
        };
        estadiaDAO.actualizarEstado(e.getCodigoEstadia(), siguiente);
    }

    public void eliminar(Estadia e) throws SQLException {
        if (!estadiaDAO.eliminar(e.getCodigoEstadia()))
            throw new IllegalStateException("No se puede eliminar una estadia finalizada");
        

    }

    
}
