package com.udh.petsalud;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.udh.petsalud.logica.ReglasSalud;

import org.junit.Test;

public class ReglasSaludTest {

    @Test
    public void fechaConFormatoCorrectoEsValida() {
        assertTrue(ReglasSalud.fechaValida("15/11/2026"));
    }

    @Test
    public void fechaMalEscritaNoEsValida() {
        assertFalse(ReglasSalud.fechaValida("2026-11-15"));
    }

    @Test
    public void mesTreceNoEsValido() {
        assertFalse(ReglasSalud.fechaValida("10/13/2026"));
    }

    @Test
    public void proximaFechaPosteriorEsValida() {
        assertTrue(ReglasSalud.proximaPosterior("10/11/2026", "10/12/2026"));
    }

    @Test
    public void proximaFechaAnteriorNoEsValida() {
        assertFalse(ReglasSalud.proximaPosterior("10/11/2026", "01/11/2026"));
    }

    @Test
    public void fechaDeHoyOFuturaEstaPendiente() {
        assertTrue(ReglasSalud.esPendiente("30/11/2026", "30/11/2026"));
        assertTrue(ReglasSalud.esPendiente("05/12/2026", "30/11/2026"));
    }

    @Test
    public void fechaPasadaNoEstaPendiente() {
        assertFalse(ReglasSalud.esPendiente("01/11/2026", "30/11/2026"));
    }
}