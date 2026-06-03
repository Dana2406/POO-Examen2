/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author hugodiaz
 */
public class Conexion {
    // Datos para la conexion
    private final String url = "jdbc:postgresql://localhost:5432/carreras";
    private final String user = "postgres";
    private final String password = "";
    
    // Método para conectar
    public Connection conectar() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch(SQLException sqle) {
            System.out.println("Error de conexion: "+sqle.getMessage());
        }
        return conn;
    }
    
}
