package com.veterinaria.desktop.vamospetdesktop;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TiendaDAO {
    private static List<Producto> carrito = new ArrayList<>();

    public static List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto WHERE stock > 0";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("categoria"),
                        rs.getDouble("precio"),
                        rs.getInt("stock"),
                        rs.getBoolean("requiere_receta"),
                        rs.getString("tipo"),
                        rs.getString("marca")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static boolean registrarProducto(String nombre, String categoria, double precio, int stock, boolean requiereReceta, String tipo, String marca) {
        String sql = "INSERT INTO producto (nombre, categoria, precio, stock, requiere_receta, tipo, marca) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, categoria);
            ps.setDouble(3, precio);
            ps.setInt(4, stock);
            ps.setBoolean(5, requiereReceta);
            ps.setString(6, tipo);
            ps.setString(7, marca);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void agregarAlCarrito(Producto p) {
        carrito.add(p);
    }

    public static List<Producto> getCarrito() {
        return carrito;
    }

    public static void removerDelCarrito(Producto p) {
        carrito.remove(p);
    }

    public static void limpiarCarrito() {
        carrito.clear();
    }

    public static double calcularTotalCarrito() {
        double total = 0;
        for (Producto p : carrito) {
            total += p.getPrecio();
        }
        return total;
    }
}