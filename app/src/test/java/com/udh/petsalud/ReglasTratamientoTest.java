package com.udh.petsalud;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.udh.petsalud.logica.ReglasTratamiento;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReglasTratamientoTest {

    private final List<String> medicamentos = Arrays.asList("Amoxicilina", "Antiparasitario");

    @Test
    public void medicamentoRepetidoSeDetecta() {
        assertTrue(ReglasTratamiento.medicamentoRepetido("amoxicilina", medicamentos));
    }

    @Test
    public void medicamentoNuevoNoEstaRepetido() {
        assertFalse(ReglasTratamiento.medicamentoRepetido("Meloxicam", medicamentos));
    }

    @Test
    public void sinTratamientosNadaEstaRepetido() {
        assertFalse(ReglasTratamiento.medicamentoRepetido("Amoxicilina", new ArrayList<>()));
    }
}