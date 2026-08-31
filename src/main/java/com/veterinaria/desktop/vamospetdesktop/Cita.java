package com.veterinaria.desktop.vamospetdesktop;

public class Cita {
    private int id;
    private String mascotaNombre;
    private String especialistaNombre;
    private String fechaHora;
    private String estado;
    private double costo;

    public Cita(int id, String mascotaNombre, String especialistaNombre, String fechaHora, String estado, double costo) {
        this.id = id;
        this.mascotaNombre = mascotaNombre;
        this.especialistaNombre = especialistaNombre;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.costo = costo;
    }

    public int getId() { return id; }
    public String getMascotaNombre() { return mascotaNombre; }
    public String getEspecialistaNombre() { return especialistaNombre; }
    public String getFechaHora() { return fechaHora; }
    public String getEstado() { return estado; }
    public double getCosto() { return costo; }

    @Override
    public String toString() {
        return "🆔 Cita #" + id + "\n" +
                "🐾 Mascota: " + mascotaNombre + "\n" +
                "🩺 Especialidad: " + especialistaNombre + "\n" +
                "📅 Fecha: " + fechaHora + "\n" +
                "📌 Estado: " + estado + "\n" +
                "----------------------------------------\n";
    }
}