package com.udh.petsalud.logica;

import com.udh.petsalud.model.Mascota;

import java.util.List;

public class ReglasMascota {

    public static final double PESO_MINIMO = 0.01;
    public static final double PESO_MAXIMO = 100;

    public static boolean pesoValido(double peso) {
        return peso >= PESO_MINIMO && peso <= PESO_MAXIMO;
    }

    public static boolean nombreRepetido(String nombre, long id, List<Mascota> mascotas) {
        for (Mascota m : mascotas) {
            if (m.getId() != id && m.getNombre().equalsIgnoreCase(nombre.trim())) {
                return true;
            }
        }
        return false;
    }

    public static boolean puedeEliminar(int cantidadTratamientos) {
        return cantidadTratamientos == 0;
    }
}