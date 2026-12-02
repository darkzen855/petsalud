package com.udh.petsalud.model;

import android.content.Context;

public class UsuarioRepositorio {

    private final PetSaludDao dao;

    public UsuarioRepositorio(Context context) {
        dao = BaseDatos.obtener(context).dao();
    }

    public boolean existeCorreo(String correo) {
        return dao.contarCorreo(correo) > 0;
    }

    public void agregar(Usuario usuario) {
        dao.agregarUsuario(usuario);
    }

    public Usuario iniciarSesion(String correo, String clave) {
        return dao.iniciarSesion(correo, clave);
    }
}