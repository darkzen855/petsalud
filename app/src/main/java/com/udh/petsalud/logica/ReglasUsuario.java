package com.udh.petsalud.logica;

public class ReglasUsuario {

    public static final int CLAVE_MINIMA = 6;

    public static boolean claveValida(String clave) {
        return clave.length() >= CLAVE_MINIMA;
    }
}