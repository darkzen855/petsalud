package com.udh.petsalud.model;

public class Tratamiento {
    private final String mascota;
    private final String medicamento;
    private final String dosis;
    private final String frecuencia;
    private final boolean recordatorio;
    private final boolean conAlimento;

    public Tratamiento(String mascota, String medicamento, String dosis,
                       String frecuencia, boolean recordatorio, boolean conAlimento) {
        this.mascota = mascota;
        this.medicamento = medicamento;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.recordatorio = recordatorio;
        this.conAlimento = conAlimento;
    }

    public String getMascota() { return mascota; }
    public String getMedicamento() { return medicamento; }
    public String getDosis() { return dosis; }
    public String getFrecuencia() { return frecuencia; }
    public boolean isRecordatorio() { return recordatorio; }
    public boolean isConAlimento() { return conAlimento; }
}