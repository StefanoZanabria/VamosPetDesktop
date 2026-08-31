package com.veterinaria.desktop.vamospetdesktop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public static List<Especialista> getEspecialistas() {
        List<Especialista> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion FROM especialidad";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Especialista(rs.getInt("id"), rs.getString("nombre"), rs.getString("descripcion")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (lista.isEmpty()) {
            lista.add(new Especialista(1, "Dr. Carlos (Medicina General)", "General"));
            lista.add(new Especialista(2, "Dra. Ana (Cirugía y Especialidades)", "Cirugía"));
        }
        return lista;
    }

    public static boolean registrarEspecialidadConHorario(String nombreDoc, String especialidad, String dia, String hora, String amPm) {
        String diaHoraFormato = dia + " - " + hora + " " + amPm;
        String nombreCompletoDoc = nombreDoc + " (" + especialidad + ")";

        String sqlCheck = "SELECT 1 FROM horario h JOIN especialidad e ON h.id = e.id WHERE e.nombre = ? AND h.dia_hora = ?";
        String sqlEsp = "INSERT INTO especialidad (nombre, descripcion) VALUES (?, ?)";
        String sqlHorario = "INSERT INTO horario (dia_hora, disponible) VALUES (?, true)";

        try (Connection con = Conexion.obtenerConexion()) {
            try (PreparedStatement psCheck = con.prepareStatement(sqlCheck)) {
                psCheck.setString(1, nombreCompletoDoc);
                psCheck.setString(2, diaHoraFormato);
                ResultSet rs = psCheck.executeQuery();
                if (rs.next()) {
                    return false;
                }
            }

            con.setAutoCommit(false);

            try (PreparedStatement psEsp = con.prepareStatement(sqlEsp)) {
                psEsp.setString(1, nombreCompletoDoc);
                psEsp.setString(2, especialidad);
                psEsp.executeUpdate();
            }

            try (PreparedStatement psHor = con.prepareStatement(sqlHorario)) {
                psHor.setString(1, diaHoraFormato);
                psHor.executeUpdate();
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> getHorariosDisponibles() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT DISTINCT dia_hora FROM horario WHERE disponible = true ORDER BY dia_hora ASC";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(rs.getString("dia_hora"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (lista.isEmpty()) {
            lista.add("Lunes - 10:00 AM");
            lista.add("Martes - 03:00 PM");
        }
        return lista;
    }

    // Método corregido para aceptar el ID de la mascota sin importar si es String o int
    public static void guardarCitaParaMascota(String correoCliente, Object mascotaId, int especialidadId, String horario) {
        String sql = "INSERT INTO cita (mascota_id, servicio_id, especialidad_id, fecha_hora, estado, costo) " +
                "VALUES (?, 1, ?, CURRENT_TIMESTAMP + INTERVAL '2 days', 'Pendiente', 50.00)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Manejamos la conversión inteligente según lo que maneje MascotaDAO
            if (mascotaId instanceof String) {
                ps.setInt(1, Integer.parseInt((String) mascotaId));
            } else {
                ps.setObject(1, mascotaId);
            }
            ps.setInt(2, especialidadId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Cita> obtenerCitasCliente(String correoCliente) {
        List<Cita> listaCitas = new ArrayList<>();
        String sql = "SELECT c.id, m.nombre as mascota_nombre, e.nombre as doc_nombre, c.fecha_hora, c.estado, c.costo FROM cita c " +
                "JOIN mascota m ON c.mascota_id = m.id " +
                "JOIN usuario u ON m.usuario_id = u.id " +
                "LEFT JOIN especialidad e ON c.especialidad_id = e.id " +
                "WHERE u.correo = ? AND c.estado = 'Pendiente' ORDER BY c.id DESC";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correoCliente);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                listaCitas.add(new Cita(
                        rs.getInt("id"),
                        rs.getString("mascota_nombre"),
                        rs.getString("doc_nombre") != null ? rs.getString("doc_nombre") : "Dr. General",
                        rs.getString("fecha_hora"),
                        rs.getString("estado"),
                        rs.getDouble("costo")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listaCitas;
    }

    public static boolean cancelarCitaPorId(int citaId, String correoCliente) {
        String sqlCheck = "SELECT c.fecha_hora FROM cita c JOIN mascota m ON c.mascota_id = m.id JOIN usuario u ON m.usuario_id = u.id WHERE c.id = ? AND u.correo = ?";

        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement psCheck = con.prepareStatement(sqlCheck)) {
            psCheck.setInt(1, citaId);
            psCheck.setString(2, correoCliente);
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) {
                Timestamp fechaCita = rs.getTimestamp("fecha_hora");
                long diferenciaHoras = (fechaCita.getTime() - System.currentTimeMillis()) / (60 * 60 * 1000);

                if (diferenciaHoras < 24) {
                    return false;
                }

                String sqlUpdate = "UPDATE cita SET estado = 'Cancelada' WHERE id = ?";
                try (PreparedStatement psUpdate = con.prepareStatement(sqlUpdate)) {
                    psUpdate.setInt(1, citaId);
                    psUpdate.executeUpdate();
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}