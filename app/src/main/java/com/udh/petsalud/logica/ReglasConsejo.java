package com.udh.petsalud.logica;

import com.udh.petsalud.model.Consejo;

import java.util.List;

public class ReglasConsejo {

    public static List<Consejo> elegir(List<Consejo> deLaEspecie, List<Consejo> generales) {
        if (deLaEspecie.isEmpty()) {
            return generales;
        }
        return deLaEspecie;
    }

    public static String formatear(List<Consejo> consejos) {
        StringBuilder texto = new StringBuilder();
        for (Consejo c : consejos) {
            texto.append("• ").append(c.getTexto()).append("\n\n");
        }
        return texto.toString().trim();
    }
}