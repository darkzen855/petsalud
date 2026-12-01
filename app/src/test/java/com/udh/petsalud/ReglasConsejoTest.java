package com.udh.petsalud;

import static org.junit.Assert.assertEquals;

import com.udh.petsalud.logica.ReglasConsejo;
import com.udh.petsalud.model.Consejo;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class ReglasConsejoTest {

    private List<Consejo> generales() {
        List<Consejo> lista = new ArrayList<>();
        lista.add(new Consejo(1, "General", "Visita al veterinario una vez al año."));
        return lista;
    }

    @Test
    public void usaLosConsejosDeLaEspecie() {
        List<Consejo> perro = new ArrayList<>();
        perro.add(new Consejo(2, "Perro", "Sácalo a pasear."));

        List<Consejo> resultado = ReglasConsejo.elegir(perro, generales());

        assertEquals("Perro", resultado.get(0).getEspecie());
    }

    @Test
    public void sinConsejosDeLaEspecieUsaLosGenerales() {
        List<Consejo> resultado = ReglasConsejo.elegir(new ArrayList<>(), generales());

        assertEquals("General", resultado.get(0).getEspecie());
    }

    @Test
    public void formateaCadaConsejoEnUnaLinea() {
        assertEquals("• Visita al veterinario una vez al año.",
                ReglasConsejo.formatear(generales()));
    }
}