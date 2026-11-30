package com.udh.petsalud.logica;

import com.udh.petsalud.model.RegistroSalud;
import com.udh.petsalud.model.Tratamiento;

import java.util.List;

public class Historial {

    public static String generarTexto(String mascota, List<Tratamiento> tratamientos,
                                      List<RegistroSalud> registros) {
        StringBuilder texto = new StringBuilder();
        texto.append("Historial de ").append(mascota).append("\n\n");

        texto.append("Tratamientos:\n");
        if (tratamientos.isEmpty()) {
            texto.append("- Sin tratamientos\n");
        }
        for (Tratamiento t : tratamientos) {
            texto.append("- ").append(t.getMedicamento()).append(", ")
                    .append(t.getDosis()).append(", ")
                    .append(t.getFrecuencia()).append("\n");
        }

        texto.append("\nRegistros de salud:\n");
        if (registros.isEmpty()) {
            texto.append("- Sin registros\n");
        }
        for (RegistroSalud r : registros) {
            texto.append("- ").append(r.getFecha()).append(" ")
                    .append(r.getTipo()).append(": ")
                    .append(r.getDetalle()).append("\n");
        }
        return texto.toString();
    }

    public static String generarAgenda(List<RegistroSalud> proximos) {
        if (proximos.isEmpty()) {
            return "No hay eventos próximos";
        }
        StringBuilder texto = new StringBuilder();
        for (RegistroSalud r : proximos) {
            texto.append(r.getProximaFecha()).append(" - ")
                    .append(r.getTipo()).append(" de ")
                    .append(r.getMascota()).append("\n");
        }
        return texto.toString().trim();
    }
}