package com.udh.petsalud;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.udh.petsalud.logica.Historial;
import com.udh.petsalud.model.RegistroSalud;
import com.udh.petsalud.model.Tratamiento;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class HistorialTest {

    @Test
    public void historialIncluyeTratamientosYRegistros() {
        List<Tratamiento> tratamientos = new ArrayList<>();
        tratamientos.add(new Tratamiento(1, 1, "Rocky", "Amoxicilina", "1 tableta",
                "Cada 8 horas", false, false));
        List<RegistroSalud> registros = new ArrayList<>();
        registros.add(new RegistroSalud(1, 1, "Rocky", "Vacuna", "10/11/2026",
                "Antirrábica", "10/11/2027"));

        String texto = Historial.generarTexto("Rocky", tratamientos, registros);

        assertTrue(texto.contains("Historial de Rocky"));
        assertTrue(texto.contains("Amoxicilina"));
        assertTrue(texto.contains("Vacuna: Antirrábica"));
    }

    @Test
    public void historialVacioLoIndica() {
        String texto = Historial.generarTexto("Luna", new ArrayList<>(), new ArrayList<>());

        assertTrue(texto.contains("Sin tratamientos"));
        assertTrue(texto.contains("Sin registros"));
    }

    @Test
    public void agendaSinEventos() {
        assertEquals("No hay eventos próximos",
                Historial.generarAgenda(new ArrayList<>(), "30/11/2026"));
    }

    @Test
    public void agendaMuestraProximaFecha() {
        List<RegistroSalud> registros = new ArrayList<>();
        registros.add(new RegistroSalud(1, 1, "Rocky", "Vacuna", "10/11/2026",
                "Antirrábica", "10/11/2027"));

        assertEquals("10/11/2027 - Vacuna de Rocky",
                Historial.generarAgenda(registros, "30/11/2026"));
    }

    @Test
    public void agendaMuestraEventoFuturoSinProximaFecha() {
        List<RegistroSalud> registros = new ArrayList<>();
        registros.add(new RegistroSalud(1, 1, "Rocky", "Visita veterinaria", "01/12/2026",
                "Control", ""));

        assertEquals("01/12/2026 - Visita veterinaria de Rocky",
                Historial.generarAgenda(registros, "30/11/2026"));
    }

    @Test
    public void agendaNoMuestraEventosPasados() {
        List<RegistroSalud> registros = new ArrayList<>();
        registros.add(new RegistroSalud(1, 1, "Rocky", "Vacuna", "10/11/2026",
                "Antirrábica", ""));

        assertEquals("No hay eventos próximos",
                Historial.generarAgenda(registros, "30/11/2026"));
    }
}