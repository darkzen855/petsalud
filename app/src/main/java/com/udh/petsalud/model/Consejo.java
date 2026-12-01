package com.udh.petsalud.model;

public class Consejo {
    private final long id;
    private final String especie;
    private final String texto;

    public Consejo(long id, String especie, String texto) {
        this.id = id;
        this.especie = especie;
        this.texto = texto;
    }

    public long getId() { return id; }
    public String getEspecie() { return especie; }
    public String getTexto() { return texto; }
}