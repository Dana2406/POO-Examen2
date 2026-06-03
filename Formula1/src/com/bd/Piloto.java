/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bd;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author hugodiaz
 */
public class Piloto {
    
    public ArrayList<Object[]> obtenerPilotos() throws SQLException {
        Conexion db = new Conexion();
        String sql = "SELECT pilo_id_piloto, pilo_nombre, pilo_paterno "
                + "FROM piloto ORDER BY pilo_id_piloto";
        
        ArrayList<Object[]> pilotos = new ArrayList();
        try (Connection con = db.conectar();
                PreparedStatement pst = con.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()) {
            
            while(rs.next()) {
                // Obtener los datos de la base y regresar una coleccion
                Object[] fila = {
                    rs.getInt("pilo_id_piloto"),
                    rs.getString("pilo_nombre"),
                    rs.getString("pilo_paterno")
                };
                pilotos.add(fila);
            }
        } catch(SQLException e) {
            System.out.println("Error al consultar en la tabla: "+e.getMessage());
        }
        return pilotos;
    }
    
    public boolean actualizarPiloto(int id, String nombre, String paterno) {
        Conexion db = new Conexion();
        String sql = "UPDATE piloto SET pilo_nombre = ?, pilo_paterno = ? WHERE pilo_id_piloto = ?";
        
        try (Connection con = db.conectar();
                PreparedStatement pst = con.prepareStatement(sql)) {
             
            pst.setString(1, nombre);
            pst.setString(2, paterno);
            pst.setInt(3, id);
            
            int filasAfectadas = pst.executeUpdate();
            return filasAfectadas > 0;
            
        } catch(SQLException e) {
            System.err.println("Error al actualizar en la tabla: "+e.getMessage());
            return false;
        }    
    }
    
    public boolean eliminarPiloto(int id) {
        Conexion db = new Conexion();
        String sql = "DELETE FROM piloto WHERE pilo_id_piloto = ?";
        
        try (Connection con = db.conectar();
                PreparedStatement pst = con.prepareStatement(sql)) {
             
            pst.setInt(1, id);
            
            int filasAfectadas = pst.executeUpdate();
            return filasAfectadas > 0;
            
        } catch(SQLException e) {
            System.err.println("Error al eliminar en la tabla: "+e.getMessage());
            return false;
        }
    }
    
    public boolean insertarPiloto(String nombre, String paterno) {
        Conexion db = new Conexion();
        String sql = "INSERT INTO piloto (pilo_nombre, pilo_paterno) VALUES (?, ?)";
        
        try (Connection con = db.conectar();
                PreparedStatement pst = con.prepareStatement(sql)) {
             
            pst.setString(1, nombre);
            pst.setString(2, paterno);
            
            int filasAfectadas = pst.executeUpdate();
            return filasAfectadas > 0;
            
        } catch(SQLException e) {
            System.err.println("Error al insertar en la tabla: "+e.getMessage());
            return false;
        }    
    }
    
}
