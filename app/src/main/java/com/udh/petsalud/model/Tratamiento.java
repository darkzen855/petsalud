package com.udh.petsalud.model;

public class Tratamiento {
    private final long id;
    private final long mascotaId;
    private final String mascota;
    private final String medicamento;
    private final String dosis;
    private final String frecuencia;
    private final boolean recordatorio;
    private final boolean conAlimento;

    public Tratamiento(long id, long mascotaId, String mascota, String medicamento, String dosis,
                       String frecuencia, boolean recordatorio, boolean conAlimento) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.mascota = mascota;
        this.medicamento = medicamento;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.recordatorio = recordatorio;
        this.conAlimento = conAlimento;
    }

    public Tratamiento(String mascota, String medicamento, String dosis,
                       String frecuencia, boolean recordatorio, boolean conAlimento) {
        this(0, 0, mascota, medicamento, dosis, frecuencia, recordatorio, conAlimento);
    }

    public long getId() { return id; }
    public long getMascotaId() { return mascotaId; }
    public String getMascota() { return mascota; }
    public String getMedicamento() { return medicamento; }
    public String getDosis() { return dosis; }
    public String getFrecuencia() { return frecuencia; }
    public boolean isRecordatorio() { return recordatorio; }
    public boolean isConAlimento() { return conAlimento; }
}