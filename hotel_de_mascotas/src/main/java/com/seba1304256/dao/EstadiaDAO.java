package com.seba1304256.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.seba1304256.database.ConexionDB;
import com.seba1304256.model.Duenio;
import com.seba1304256.model.Estadia;
import com.seba1304256.model.EstadiaEspecial;
import com.seba1304256.model.EstadiaEstandar;
import com.seba1304256.model.EstadiaVip;


public class EstadiaDAO {
    public String generarSiguienteCodigo() throws SQLException{
        String sql = "SELECT NVL (MAX(TO_NUMBER(SUBSTR(codigo_estadia,5))),0)+1 AS siguiente FROM estadias";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    int siguiente = rs.getInt("siguiente");
                    if (siguiente > 999){
                        throw new SQLException("Se alcanzo el limete de codigos de estadia (EST-999). ");

                    }
                    return String.format("EST-%03d", siguiente);
                }
            }
            return "EST-001";
    }

    public boolean insertar(Estadia estadia) throws SQLException{
        String sql = "INSERT INTO estadias("+"codigo_estadia, tipo_estadia, nombre_mascota, especie, noches, fecha_ingreso,estado,"
                                            + "incluye_paseos, cantidad_paseos_diarios,"
                                            + "tipo_habitacion, alimentacion_premium,"
                                            + "requiere_medicacion, cantidad_administraciones_diarias,"
                                            + "costo_total, duenio_id"
                                            +") VALUES  (?,?,?,?,?,?,?,?,?,?,?,?,?,?, (SELECT id FROM duenios WHERE rut = ?)) ";
        String codigo = estadia.getCodigoEstadia();
        if(codigo == null || codigo.isBlank()){
            codigo = generarSiguienteCodigo();
            estadia.setCodigoEstadia(codigo);
        }

        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ){
                ps.setString(1, codigo);
                ps.setString(3, estadia.getNombreMascota());
                ps.setString(4, estadia.getEspecie());
                ps.setInt(5, estadia.getNoches());
                ps.setDate(6, Date.valueOf(estadia.getFechaIngreso()));
                ps.setString(7,"Registrada");

                ps.setString(8, "N");
                ps.setInt(9, 0);
                ps.setNull(10, Types.VARCHAR);
                ps.setString(11,"N");
                ps.setString(12, "N");
                ps.setInt(13, 0);

                if(estadia instanceof EstadiaEstandar){
                    EstadiaEstandar est = (EstadiaEstandar) estadia;
                    ps.setString(2, "EstadiaEstandar");
                    ps.setString(8, est.isIncluyePaseos() ? "S":"N");
                    ps.setInt(9, est.getCantidadPaseosDiarios());
                }else if (estadia instanceof EstadiaVip){
                    EstadiaVip vip = (EstadiaVip) estadia;
                    ps.setString(2, "EstadiaVIP");
                    ps.setString(10, vip.getTipoHabitacion());
                    ps.setString(11, vip.isAlimentacionPremiun()? "S": "N");

                }else if (estadia instanceof EstadiaEspecial){
                    EstadiaEspecial esp = (EstadiaEspecial) estadia;
                    ps.setString(2, "EstadiaEspecial");
                    ps.setString(12, esp.isRequiereMedicacion()? "S":"N");
                    ps.setInt(13, esp.getCantidadAdministracionDiarias());
                }

                ps.setDouble(14, estadia.calcularCostoTotal());
                ps.setString(15, estadia.getDuenio().getRut());

                return ps.executeUpdate() > 0;
            }
    }
    public List<Estadia> listartodo() throws SQLException{
        List<Estadia> lista = new ArrayList<>();
        String sql = "SELECT e.*, d.rut, d.nombre_completo, d.telefono, d.correo "
                    + "FROM estadias e "
                    + "INNER JOIN duenios d ON e.duenio_id = d.id "
                    +"ORDER BY e.codigo_estadia";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    Duenio duenio = new Duenio(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                    );
                    String codigo = rs.getString("codigo_estadia");
                    String tipo = rs.getString("tipo_estadia");
                    String mascota = rs.getString("nombre_mascota");
                    String especie = rs.getString("especie");
                    int noches = rs.getInt("noches");
                    var fechaIngreso = rs.getDate("fecha_ingreso").toLocalDate();
                    String estado = rs.getString("estado");
                    Estadia estadia = null;

                    switch (tipo) {
                        case "EstadiaEstandar":
                            boolean incluyePaseos = "S".equals(rs.getString("incluye_paseos"));
                            int cantPaseos = rs.getInt("cantidad_paseos_diarios");
                            estadia = new EstadiaEstandar(codigo, mascota, especie, noches, fechaIngreso, estado, duenio, incluyePaseos, cantPaseos);
                            
                            break;
                        case "EstadiaVIP":
                            String tipoHab = rs.getString("tipo_habitacion");
                            boolean alimentoPremiun = "S".equals(rs.getString("alimentacion_premium"));
                            estadia = new EstadiaVip(codigo, mascota, especie, noches, fechaIngreso, estado, duenio, tipoHab, alimentoPremiun);
                            break;
                        case "EstadiaEspecial":
                            boolean requiereMedicacion = "S".equals(rs.getString("requiere_medicacion"));
                            int cantidadAdministrar = rs.getInt("cantidad_administraciones_diarias");
                            estadia = new EstadiaEspecial(codigo, mascota, especie, noches, fechaIngreso, estado, duenio, requiereMedicacion, cantidadAdministrar);
                        break;

                    }
                    if (estadia != null) {
                        lista.add(estadia);
                        
                    }
                }
            }
        return lista;           
    }

    public boolean actualizarEstado(String codigoEstadia, String nuevoEstado) throws SQLException{
        String sqlConsulta = "SELECT estado FROM  estadias WHERE codigo_estadia = ?";
        String sqlUpdate = "UPDATE estadias SET estado = ? WHERE codigo_estadia = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement psConsulta = conn.prepareStatement(sqlConsulta);
            ){
                psConsulta.setString(1, codigoEstadia);
                String estadoActual;
                try(ResultSet rs = psConsulta.executeQuery()){
                    if(!rs.next()){
                        throw new IllegalArgumentException("no existe una estadia con el codigo" + codigoEstadia);

                    }
                    estadoActual = rs.getString("estado");
                }
                if("Finalizada".equals(estadoActual)){
                    throw new IllegalStateException("la estadia" + codigoEstadia + "esta Finalizada y bloqueada para modificaciones");

                }
                String siguientePermitido;
                switch (estadoActual) {
                    case "Registrada":
                        siguientePermitido = "Confirmada";

                        break;
                    case "Confirmada":
                        siguientePermitido = "En alojamiento";
                        break;
                    case "En alojamiento":
                        siguientePermitido = "Finalizada";
                        break;
                    default:
                        throw new IllegalStateException("Estado actual desconocido: " + estadoActual );
                }
                if (!siguientePermitido.equals(nuevoEstado)){
                    throw new IllegalStateException("transicion no permitida: de '" + estadoActual + "' solo puede anvanzar a'" + siguientePermitido + "'");

                }
                try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate)){
                    psUpdate.setString(1, nuevoEstado);
                    psUpdate.setString(2, codigoEstadia);
                    return psUpdate.executeUpdate() > 0;
                    
                }
            }

    }

    public boolean eliminar(String codigo) throws SQLException {
        String slq = "DELETE FROM estadias WHERE codigo_estadia = ? AND estado <> 'Finalizada'";
        try (Connection  conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(slq)){
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
            }

    }
}
