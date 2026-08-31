package com.veterinaria.desktop.vamospetdesktop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:postgresql://localhost:5432/vamospet_db";
    private static final String USUARIO = "postgres";
    private static final String CONTRASENA = "stefano";
    public static Connection obtenerConexion() {
        try {
            return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar a PostgreSQL: " + e.getMessage());
            return null;
        }
    }
}