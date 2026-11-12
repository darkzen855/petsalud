package com.udh.petsalud.model;

import java.util.ArrayList;
import java.util.List;

public class TratamientoRepositorio {

    private static final List<Tratamiento> lista = new ArrayList<>();

    static {
        lista.add(new Tratamiento("Rocky", "Amoxicilina", "1 tableta", "Cada 8 horas", true, true));
        lista.add(new Tratamiento("Luna", "Antiparasitario", "5 ml", "Cada 24 horas", false, false));
    }

    public static List<Tratamiento> obtenerTodos() {
        return new ArrayList<>(lista);
    }

    public static void agregar(Tratamiento tratamiento) {
        lista.add(tratamiento);
    }

    public static void eliminar(Tratamiento tratamiento) {
        lista.remove(tratamiento);
    }
}