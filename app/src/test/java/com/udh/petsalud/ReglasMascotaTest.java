package com.udh.petsalud;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.udh.petsalud.logica.ReglasMascota;
import com.udh.petsalud.model.Mascota;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class ReglasMascotaTest {

    private List<Mascota> listaEjemplo() {
        List<Mascota> lista = new ArrayList<>();
        lista.add(new Mascota(1, "Rocky", "Perro", "Labrador", "Macho", "3 años", 28.5));
        lista.add(new Mascota(2, "Luna", "Gato", "Siamés", "Hembra", "2 años", 4.2));
        return lista;
    }

    @Test
    public void pesoDentroDelRangoEsValido() {
        assertTrue(ReglasMascota.pesoValido(12.5));
    }

    @Test
    public void pesoCeroNoEsValido() {
        assertFalse(ReglasMascota.pesoValido(0));
    }

    @Test
    public void pesoMayorA100NoEsValido() {
        assertFalse(ReglasMascota.pesoValido(150));
    }

    @Test
    public void nombreRepetidoSeDetecta() {
        assertTrue(ReglasMascota.nombreRepetido("rocky", 0, listaEjemplo()));
    }

    @Test
    public void nombreNuevoNoEstaRepetido() {
        assertFalse(ReglasMascota.nombreRepetido("Max", 0, listaEjemplo()));
    }

    @Test
    public void alEditarSuPropioNombreNoCuentaComoRepetido() {
        assertFalse(ReglasMascota.nombreRepetido("Rocky", 1, listaEjemplo()));
    }

    @Test
    public void mascotaSinTratamientosSePuedeEliminar() {
        assertTrue(ReglasMascota.puedeEliminar(0));
    }

    @Test
    public void mascotaConTratamientosNoSePuedeEliminar() {
        assertFalse(ReglasMascota.puedeEliminar(2));
    }
}