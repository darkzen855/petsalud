package com.udh.petsalud.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "registros_salud")
public class RegistroSalud {
    @PrimaryKey(autoGenerate = true)
    private final long id;
    @ColumnInfo(name = "mascota_id")
    private final long mascotaId;
    @Ignore
    private String mascota;
    private final String tipo;
    private final String fecha;
    private final String detalle;
    @ColumnInfo(name = "proxima_fecha")
    private final String proximaFecha;

    public RegistroSalud(long id, long mascotaId, String tipo,
                         String fecha, String detalle, String proximaFecha) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.tipo = tipo;
        this.fecha = fecha;
        this.detalle = detalle;
        this.proximaFecha = proximaFecha;
    }

    @Ignore
    public RegistroSalud(long id, long mascotaId, String mascota, String tipo,
                         String fecha, String detalle, String proximaFecha) {
        this(id, mascotaId, tipo, fecha, detalle, proximaFecha);
        this.mascota = mascota;
    }

    public long getId() { return id; }
    public long getMascotaId() { return mascotaId; }
    public String getMascota() { return mascota; }
    public void setMascota(String mascota) { this.mascota = mascota; }
    public String getTipo() { return tipo; }
    public String getFecha() { return fecha; }
    public String getDetalle() { return detalle; }
    public String getProximaFecha() { return proximaFecha; }
}