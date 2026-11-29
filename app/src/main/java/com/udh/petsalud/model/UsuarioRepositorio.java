package com.udh.petsalud.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;

public class UsuarioRepositorio {

    private final BaseDatos baseDatos;

    public UsuarioRepositorio(Context context) {
        baseDatos = new BaseDatos(context);
    }

    public boolean existeCorreo(String correo) {
        Cursor c = baseDatos.getReadableDatabase().rawQuery(
                "SELECT id FROM usuarios WHERE correo = ? COLLATE NOCASE",
                new String[]{correo});
        boolean existe = c.moveToFirst();
        c.close();
        return existe;
    }

    public void agregar(Usuario usuario) {
        ContentValues v = new ContentValues();
        v.put("nombre", usuario.getNombre());
        v.put("correo", usuario.getCorreo());
        v.put("clave", usuario.getClave());
        baseDatos.getWritableDatabase().insert("usuarios", null, v);
    }

    public Usuario iniciarSesion(String correo, String clave) {
        Usuario usuario = null;
        Cursor c = baseDatos.getReadableDatabase().rawQuery(
                "SELECT nombre, correo, clave FROM usuarios WHERE correo = ? COLLATE NOCASE AND clave = ?",
                new String[]{correo, clave});
        if (c.moveToFirst()) {
            usuario = new Usuario(c.getString(0), c.getString(1), c.getString(2));
        }
        c.close();
        return usuario;
    }
}