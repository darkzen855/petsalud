package com.udh.petsalud.logica;

import java.util.List;

public class ReglasTratamiento {

    public static boolean medicamentoRepetido(String medicamento, List<String> medicamentosActuales) {
        for (String m : medicamentosActuales) {
            if (m.equalsIgnoreCase(medicamento.trim())) {
                return true;
            }
        }
        return false;
    }
}