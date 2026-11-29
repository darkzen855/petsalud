package com.udh.petsalud;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.udh.petsalud.logica.ReglasUsuario;

import org.junit.Test;

public class ReglasUsuarioTest {

    @Test
    public void claveDeSeisCaracteresEsValida() {
        assertTrue(ReglasUsuario.claveValida("abc123"));
    }

    @Test
    public void claveCortaNoEsValida() {
        assertFalse(ReglasUsuario.claveValida("abc"));
    }
}