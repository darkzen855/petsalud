package com.udh.petsalud.model;

import java.util.ArrayList;
import java.util.List;

public class MascotaRepositorio {

    private static final List<Mascota> lista = new ArrayList<>();

    static {
        lista.add(new Mascota("Rocky", "Perro", "Labrador", "Macho", "3 años", 28.5));
        lista.add(new Mascota("Luna", "Gato", "Siamés", "Hembra", "2 años", 4.2));
        lista.add(new Mascota("Max", "Perro", "Bulldog", "Macho", "5 años", 24.0));
        lista.add(new Mascota("Nube", "Conejo", "Cabeza de león", "Hembra", "1 año", 1.8));
        lista.add(new Mascota("Kiwi", "Ave", "Periquito", "Macho", "8 meses", 0.04));
        lista.add(new Mascota("Mía", "Gato", "Mestizo", "Hembra", "4 años", 3.9));
    }

    public static List<Mascota> obtenerMascotasEjemplo() {
        return lista;
    }

    public static void agregar(Mascota mascota) {
        lista.add(mascota);
    }

    public static void eliminar(Mascota mascota) {
        lista.remove(mascota);
    }

    public static List<String> obtenerNombres() {
        List<String> nombres = new ArrayList<>();
        for (Mascota m : lista) {
            nombres.add(m.getNombre());
        }
        return nombres;
    }
}