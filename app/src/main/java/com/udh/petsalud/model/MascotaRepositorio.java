package com.udh.petsalud.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class MascotaRepositorio {

    private static final String COLUMNAS = "SELECT id, nombre, especie, raza, sexo, edad, peso FROM mascotas";

    private final BaseDatos baseDatos;

    public MascotaRepositorio(Context context) {
        baseDatos = new BaseDatos(context);
    }

    public List<Mascota> listar() {
        List<Mascota> lista = new ArrayList<>();
        Cursor c = baseDatos.getReadableDatabase().rawQuery(COLUMNAS + " ORDER BY nombre", null);
        while (c.moveToNext()) {
            lista.add(leer(c));
        }
        c.close();
        return lista;
    }

    public Mascota buscarPorId(long id) {
        Mascota mascota = null;
        Cursor c = baseDatos.getReadableDatabase().rawQuery(COLUMNAS + " WHERE id = ?",
                new String[]{String.valueOf(id)});
        if (c.moveToFirst()) {
            mascota = leer(c);
        }
        c.close();
        return mascota;
    }

    public List<String> obtenerNombres() {
        List<String> nombres = new ArrayList<>();
        for (Mascota m : listar()) {
            nombres.add(m.getNombre());
        }
        return nombres;
    }

    public void agregar(Mascota mascota) {
        baseDatos.getWritableDatabase().insert("mascotas", null, valores(mascota));
    }

    public void actualizar(Mascota mascota) {
        baseDatos.getWritableDatabase().update("mascotas", valores(mascota), "id = ?",
                new String[]{String.valueOf(mascota.getId())});
    }

    public void eliminar(long id) {
        baseDatos.getWritableDatabase().delete("mascotas", "id = ?",
                new String[]{String.valueOf(id)});
    }

    private Mascota leer(Cursor c) {
        return new Mascota(c.getLong(0), c.getString(1), c.getString(2), c.getString(3),
                c.getString(4), c.getString(5), c.getDouble(6));
    }

    private ContentValues valores(Mascota m) {
        ContentValues v = new ContentValues();
        v.put("nombre", m.getNombre());
        v.put("especie", m.getEspecie());
        v.put("raza", m.getRaza());
        v.put("sexo", m.getSexo());
        v.put("edad", m.getEdad());
        v.put("peso", m.getPesoKg());
        return v;
    }
}