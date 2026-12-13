package com.seba1304256.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.seba1304256.database.ConexionDB;
import com.seba1304256.model.Duenio;

public class DuenioDAO {
     public boolean insertar(Duenio duenio) throws SQLException{
        String sql = "INSERT INTO duenios (rut, nombre_completo,telefono,correo) VALUES(?,?,?,?)";
        try (Connection conn= ConexionDB.obtenerConexion();
    PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, duenio.getRut());
            ps.setString(2, duenio.getNombreCompleto());
            ps.setString(3, duenio.getTelefono());
            ps.setString(4, duenio.getCorreo());
            return ps.executeUpdate() > 0;
        }
    }

    public Duenio buscarPorRut(String rut ) throws SQLException{
        String sql = "SELECT rut, nombre_completo, telefono, correo FROM duenios WHERE rut = ? ";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql)){
                ps.setString(1, rut);
                try (ResultSet rs = ps.executeQuery()){
                    if(rs.next()){
                        return new Duenio(
                            rs.getString("rut"),
                            rs.getString("nombre_completo"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                        );
                    }
                }
            }
            return null;
    }
    public List<Duenio> listarTodos() throws SQLException{
        List<Duenio> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono, correo FROM duenios ORDER BY nombre_completo ";
        try (Connection conn = ConexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while (rs.next()){
                    lista.add(new Duenio(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                    ));
                }
            }
            return lista;
    }
}
