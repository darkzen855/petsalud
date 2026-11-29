package com.udh.petsalud.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class RegistroSaludRepositorio {

    private static final String CONSULTA = "SELECT r.id, r.mascota_id, m.nombre, r.tipo, r.fecha, "
            + "r.detalle, r.proxima_fecha "
            + "FROM registros_salud r INNER JOIN mascotas m ON m.id = r.mascota_id ";

    private final BaseDatos baseDatos;

    public RegistroSaludRepositorio(Context context) {
        baseDatos = new BaseDatos(context);
    }

    public List<RegistroSalud> listar() {
        return consultar(CONSULTA + "ORDER BY r.id DESC", null);
    }

    public List<RegistroSalud> listarPorMascota(long mascotaId) {
        return consultar(CONSULTA + "WHERE r.mascota_id = ? ORDER BY r.id DESC",
                new String[]{String.valueOf(mascotaId)});
    }

    public List<RegistroSalud> listarProximos() {
        return consultar(CONSULTA + "WHERE r.proxima_fecha <> '' ORDER BY r.id DESC", null);
    }

    public void agregar(RegistroSalud r) {
        ContentValues v = new ContentValues();
        v.put("mascota_id", r.getMascotaId());
        v.put("tipo", r.getTipo());
        v.put("fecha", r.getFecha());
        v.put("detalle", r.getDetalle());
        v.put("proxima_fecha", r.getProximaFecha());
        baseDatos.getWritableDatabase().insert("registros_salud", null, v);
    }

    public void eliminar(long id) {
        baseDatos.getWritableDatabase().delete("registros_salud", "id = ?",
                new String[]{String.valueOf(id)});
    }

    private List<RegistroSalud> consultar(String sql, String[] argumentos) {
        List<RegistroSalud> lista = new ArrayList<>();
        Cursor c = baseDatos.getReadableDatabase().rawQuery(sql, argumentos);
        while (c.moveToNext()) {
            lista.add(new RegistroSalud(c.getLong(0), c.getLong(1), c.getString(2),
                    c.getString(3), c.getString(4), c.getString(5), c.getString(6)));
        }
        c.close();
        return lista;
    }
}