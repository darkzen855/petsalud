package com.udh.petsalud.model;

public class Mascota {
    private final String nombre;
    private final String especie;
    private final String raza;
    private final String sexo;
    private final String edad;
    private final double pesoKg;

    public Mascota(String nombre, String especie, String raza, String sexo, String edad, double pesoKg) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.sexo = sexo;
        this.edad = edad;
        this.pesoKg = pesoKg;
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getRaza() { return raza; }
    public String getSexo() { return sexo; }
    public String getEdad() { return edad; }
    public double getPesoKg() { return pesoKg; }
}