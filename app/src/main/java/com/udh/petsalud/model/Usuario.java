package com.udh.petsalud.model;

public class Usuario {
    private final String nombre;
    private final String correo;
    private final String clave;

    public Usuario(String nombre, String correo, String clave) {
        this.nombre = nombre;
        this.correo = correo;
        this.clave = clave;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getClave() { return clave; }
}