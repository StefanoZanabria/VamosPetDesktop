package com.veterinaria.desktop.vamospetdesktop;

public class Usuario {
    private String correo;
    private String contrasena;
    private int rol; // 1 = Cliente, 2 = Admin normal, 3 = Admin Supremo

    public Usuario(String correo, String contrasena, int rol) {
        this.correo = correo;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public String getCorreo() { return correo; }
    public String getContrasena() { return contrasena; }
    public int getRol() { return rol; }
    public void setRol(int rol) { this.rol = rol; }
}