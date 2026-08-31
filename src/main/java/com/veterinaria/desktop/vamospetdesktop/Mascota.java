package com.veterinaria.desktop.vamospetdesktop;

public class Mascota {
    private int idUnico;
    private String nombre;
    private String especie;
    private String propietarioCorreo;

    public Mascota(int idUnico, String nombre, String especie, String propietarioCorreo) {
        this.idUnico = idUnico;
        this.nombre = nombre;
        this.especie = especie;
        this.propietarioCorreo = propietarioCorreo;
    }

    public int getIdUnico() { return idUnico; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getPropietarioCorreo() { return propietarioCorreo; }

    @Override
    public String toString() {
        return nombre + " (" + especie + ")";
    }
}