package com.veterinaria.desktop.vamospetdesktop;

public class Producto {
    private int id;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;
    private boolean requiereReceta;
    private String tipo;
    private String marca;

    public Producto(int id, String nombre, String categoria, double precio, int stock, boolean requiereReceta, String tipo, String marca) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.requiereReceta = requiereReceta;
        this.tipo = tipo;
        this.marca = marca;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public boolean isRequiereReceta() { return requiereReceta; }
    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }

    @Override
    public String toString() {
        return nombre + " (" + marca + ") - S/ " + String.format("%.2f", precio);
    }
}