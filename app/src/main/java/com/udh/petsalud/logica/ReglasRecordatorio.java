package com.udh.petsalud.logica;

import java.util.Calendar;

public class ReglasRecordatorio {

    public static final long UN_MINUTO = 60 * 1000L;
    public static final long UNA_HORA = 60 * UN_MINUTO;

    public static int horas(String frecuencia) {
        return Integer.parseInt(frecuencia.replaceAll("[^0-9]", ""));
    }

    public static long avisoDeFecha(String fecha, long ahora) {
        Calendar c = Calendar.getInstance();
        c.set(Integer.parseInt(fecha.substring(6)),
                Integer.parseInt(fecha.substring(3, 5)) - 1,
                Integer.parseInt(fecha.substring(0, 2)), 9, 0, 0);
        c.set(Calendar.MILLISECOND, 0);
        c.add(Calendar.DAY_OF_MONTH, -1);
        long aviso = c.getTimeInMillis();
        if (aviso < ahora) {
            return ahora + UN_MINUTO;
        }
        return aviso;
    }
}