package com.udh.petsalud.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "consejos")
public class Consejo {
    @PrimaryKey(autoGenerate = true)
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