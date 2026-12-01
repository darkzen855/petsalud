package com.udh.petsalud;

import static org.junit.Assert.assertEquals;

import com.udh.petsalud.logica.ReglasRecordatorio;

import org.junit.Test;

import java.util.Calendar;

public class ReglasRecordatorioTest {

    private long nueveDeLaManana(int dia, int mes, int anio) {
        Calendar c = Calendar.getInstance();
        c.set(anio, mes - 1, dia, 9, 0, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTimeInMillis();
    }

    @Test
    public void leeLasHorasDeLaFrecuencia() {
        assertEquals(8, ReglasRecordatorio.horas("Cada 8 horas"));
    }

    @Test
    public void avisaUnDiaAntesALasNueve() {
        long ahora = nueveDeLaManana(1, 12, 2026);
        assertEquals(nueveDeLaManana(9, 12, 2026),
                ReglasRecordatorio.avisoDeFecha("10/12/2026", ahora));
    }

    @Test
    public void siYaPasoLaHoraAvisaEnUnMinuto() {
        long ahora = nueveDeLaManana(10, 12, 2026);
        assertEquals(ahora + ReglasRecordatorio.UN_MINUTO,
                ReglasRecordatorio.avisoDeFecha("10/12/2026", ahora));
    }
}
