package com.veterinaria.desktop.vamospetdesktop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {

    public static String registrarMascota(String nombre, String especie, String correoPropietario) {
        String sqlUsuario = "SELECT id FROM usuario WHERE correo = ?";
        // Inserción directa y limpia usando únicamente las columnas esenciales
        String sqlInsert = "INSERT INTO mascota (usuario_id, nombre, especie) VALUES (?, ?, ?)";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement psUser = con.prepareStatement(sqlUsuario)) {

            psUser.setString(1, correoPropietario);
            ResultSet rsUser = psUser.executeQuery();

            if (rsUser.next()) {
                int usuarioId = rsUser.getInt("id");

                try (PreparedStatement psInsert = con.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    psInsert.setInt(1, usuarioId);
                    psInsert.setString(2, nombre);
                    psInsert.setString(3, especie);
                    psInsert.executeUpdate();

                    ResultSet rsKeys = psInsert.getGeneratedKeys();
                    if (rsKeys.next()) {
                        return String.valueOf(rsKeys.getInt("id"));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static List<Mascota> obtenerMascotasDeCliente(String correoCliente) {
        List<Mascota> lista = new ArrayList<>();
        String sql = "SELECT m.id, m.nombre, m.especie FROM mascota m " +
                "JOIN usuario u ON m.usuario_id = u.id " +
                "WHERE u.correo = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correoCliente);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Mascota(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        correoCliente
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}