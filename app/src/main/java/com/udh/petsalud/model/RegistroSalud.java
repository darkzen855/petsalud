package com.udh.petsalud.model;

public class RegistroSalud {
    private final long id;
    private final long mascotaId;
    private final String mascota;
    private final String tipo;
    private final String fecha;
    private final String detalle;
    private final String proximaFecha;

    public RegistroSalud(long id, long mascotaId, String mascota, String tipo,
                         String fecha, String detalle, String proximaFecha) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.mascota = mascota;
        this.tipo = tipo;
        this.fecha = fecha;
        this.detalle = detalle;
        this.proximaFecha = proximaFecha;
    }

    public long getId() { return id; }
    public long getMascotaId() { return mascotaId; }
    public String getMascota() { return mascota; }
    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public String getDetalle() { return detalle; }
    public String getProximaFecha() { return proximaFecha; }
}