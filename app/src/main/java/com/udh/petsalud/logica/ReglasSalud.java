package com.udh.petsalud.logica;

public class ReglasSalud {

    public static boolean fechaValida(String fecha) {
        if (!fecha.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return false;
        }
        int dia = Integer.parseInt(fecha.substring(0, 2));
        int mes = Integer.parseInt(fecha.substring(3, 5));
        return dia >= 1 && dia <= 31 && mes >= 1 && mes <= 12;
    }

    public static boolean proximaPosterior(String fecha, String proxima) {
        if (!fechaValida(fecha) || !fechaValida(proxima)) {
            return false;
        }
        return comoNumero(proxima) > comoNumero(fecha);
    }

    public static boolean esPendiente(String fecha, String hoy) {
        if (!fechaValida(fecha) || !fechaValida(hoy)) {
            return false;
        }
        return comoNumero(fecha) >= comoNumero(hoy);
    }

    private static int comoNumero(String fecha) {
        String anio = fecha.substring(6, 10);
        String mes = fecha.substring(3, 5);
        String dia = fecha.substring(0, 2);
        return Integer.parseInt(anio + mes + dia);
    }
}