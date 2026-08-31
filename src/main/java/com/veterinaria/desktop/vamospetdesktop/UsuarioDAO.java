package com.veterinaria.desktop.vamospetdesktop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public static boolean existeCorreo(String correo) {
        String sql = "SELECT * FROM usuario WHERE correo = ?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Usuario iniciarSesion(String correo, String contrasena, int rolIntentado) {
        String sql = "SELECT * FROM usuario WHERE correo = ? AND contrasena = ?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int rolBD = rs.getInt("rol_id");
                // Si entra como Admin (2 o 3), validamos que tenga permisos
                if (rolIntentado == 2 && rolBD == 1) {
                    return null; // Intentó entrar como admin siendo cliente
                }
                // Si entra como cliente, permitimos que tanto clientes como admins entren a su portal de cliente
                return new Usuario(rs.getString("correo"), rs.getString("contrasena"), rolIntentado == 1 ? 1 : rolBD);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void registrarCliente(String correo, String contrasena) {
        String sql = "INSERT INTO usuario (nombre, correo, contrasena, rol_id) VALUES ('Cliente Nuevo', ?, ?, 1)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, contrasena);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean ascenderAAdmin(String correo) {
        String sql = "UPDATE usuario SET rol_id = 2 WHERE correo = ?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean eliminarAdministrador(String correo) {
        if ("admin@vamospet.com".equalsIgnoreCase(correo)) {
            return false;
        }
        String sql = "UPDATE usuario SET rol_id = 1 WHERE correo = ?"; // Los baja a clientes en lugar de borrarlos
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean eliminarUsuarioPorCorreo(String correo) {
        if ("admin@vamospet.com".equalsIgnoreCase(correo)) {
            return false;
        }
        String sql = "DELETE FROM usuario WHERE correo = ?";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> obtenerListaClientes() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT correo FROM usuario WHERE rol_id = 1";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(rs.getString("correo"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static List<String> obtenerListaAdmins() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT correo FROM usuario WHERE rol_id = 2";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(rs.getString("correo"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}