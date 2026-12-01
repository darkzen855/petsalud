package com.udh.petsalud.model;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuarios", indices = {@Index(value = "correo", unique = true)})
public class Usuario {
    @PrimaryKey(autoGenerate = true)
    private final long id;
    private final String nombre;
    private final String correo;
    private final String clave;

    public Usuario(long id, String nombre, String correo, String clave) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.clave = clave;
    }

    @Ignore
    public Usuario(String nombre, String correo, String clave) {
        this(0, nombre, correo, clave);
    }

    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getClave() { return clave; }
}