package com.udh.petsalud.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "tratamientos")
public class Tratamiento {
    @PrimaryKey(autoGenerate = true)
    private final long id;
    @ColumnInfo(name = "mascota_id")
    private final long mascotaId;
    @Ignore
    private String mascota;
    private final String medicamento;
    private final String dosis;
    private final String frecuencia;
    private final boolean recordatorio;
    @ColumnInfo(name = "con_alimento")
    private final boolean conAlimento;

    public Tratamiento(long id, long mascotaId, String medicamento, String dosis,
                       String frecuencia, boolean recordatorio, boolean conAlimento) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.medicamento = medicamento;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.recordatorio = recordatorio;
        this.conAlimento = conAlimento;
    }

    @Ignore
    public Tratamiento(long id, long mascotaId, String mascota, String medicamento, String dosis,
                       String frecuencia, boolean recordatorio, boolean conAlimento) {
        this(id, mascotaId, medicamento, dosis, frecuencia, recordatorio, conAlimento);
        this.mascota = mascota;
    }

    public long getId() { return id; }
    public long getMascotaId() { return mascotaId; }
    public String getMascota() { return mascota; }
    public void setMascota(String mascota) { this.mascota = mascota; }
    public String getMedicamento() { return medicamento; }
    public String getDosis() { return dosis; }
    public String getFrecuencia() { return frecuencia; }
    public boolean isRecordatorio() { return recordatorio; }
    public boolean isConAlimento() { return conAlimento; }
}