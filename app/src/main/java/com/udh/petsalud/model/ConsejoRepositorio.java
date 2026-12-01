package com.udh.petsalud.model;

import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class ConsejoRepositorio {

    private final BaseDatos baseDatos;

    public ConsejoRepositorio(Context context) {
        baseDatos = new BaseDatos(context);
    }

    public List<Consejo> listarPorEspecie(String especie) {
        List<Consejo> lista = new ArrayList<>();
        Cursor c = baseDatos.getReadableDatabase().rawQuery(
                "SELECT id, especie, texto FROM consejos WHERE especie = ?",
                new String[]{especie});
        while (c.moveToNext()) {
            lista.add(new Consejo(c.getLong(0), c.getString(1), c.getString(2)));
        }
        c.close();
        return lista;
    }
}