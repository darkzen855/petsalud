package com.udh.petsalud.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class TratamientoRepositorio {

    private static final String CONSULTA = "SELECT t.id, t.mascota_id, m.nombre, t.medicamento, "
            + "t.dosis, t.frecuencia, t.recordatorio, t.con_alimento "
            + "FROM tratamientos t INNER JOIN mascotas m ON m.id = t.mascota_id ";

    private final BaseDatos baseDatos;

    public TratamientoRepositorio(Context context) {
        baseDatos = new BaseDatos(context);
    }

    public List<Tratamiento> listar() {
        return consultar(CONSULTA + "ORDER BY t.id DESC", null);
    }

    public List<Tratamiento> listarPorMascota(long mascotaId) {
        return consultar(CONSULTA + "WHERE t.mascota_id = ? ORDER BY t.id DESC",
                new String[]{String.valueOf(mascotaId)});
    }

    public int contarPorMascota(long mascotaId) {
        Cursor c = baseDatos.getReadableDatabase().rawQuery(
                "SELECT COUNT(*) FROM tratamientos WHERE mascota_id = ?",
                new String[]{String.valueOf(mascotaId)});
        c.moveToFirst();
        int cantidad = c.getInt(0);
        c.close();
        return cantidad;
    }

    public List<String> listarMedicamentos(long mascotaId) {
        List<String> lista = new ArrayList<>();
        Cursor c = baseDatos.getReadableDatabase().rawQuery(
                "SELECT medicamento FROM tratamientos WHERE mascota_id = ?",
                new String[]{String.valueOf(mascotaId)});
        while (c.moveToNext()) {
            lista.add(c.getString(0));
        }
        c.close();
        return lista;
    }

    public long agregar(Tratamiento t) {
        ContentValues v = new ContentValues();
        v.put("mascota_id", t.getMascotaId());
        v.put("medicamento", t.getMedicamento());
        v.put("dosis", t.getDosis());
        v.put("frecuencia", t.getFrecuencia());
        v.put("recordatorio", t.isRecordatorio() ? 1 : 0);
        v.put("con_alimento", t.isConAlimento() ? 1 : 0);
        return baseDatos.getWritableDatabase().insert("tratamientos", null, v);
    }

    public void eliminar(long id) {
        baseDatos.getWritableDatabase().delete("tratamientos", "id = ?",
                new String[]{String.valueOf(id)});
    }

    private List<Tratamiento> consultar(String sql, String[] argumentos) {
        List<Tratamiento> lista = new ArrayList<>();
        Cursor c = baseDatos.getReadableDatabase().rawQuery(sql, argumentos);
        while (c.moveToNext()) {
            lista.add(new Tratamiento(c.getLong(0), c.getLong(1), c.getString(2), c.getString(3),
                    c.getString(4), c.getString(5), c.getInt(6) == 1, c.getInt(7) == 1));
        }
        c.close();
        return lista;
    }
}