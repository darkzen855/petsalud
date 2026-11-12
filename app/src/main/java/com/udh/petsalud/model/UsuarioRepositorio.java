package com.udh.petsalud.model;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositorio {
    private static final List<Usuario> lista = new ArrayList<>();

    static {
        lista.add(new Usuario("Victor", "demo@petsalud.com", "123456"));
    }

    public static boolean existeCorreo(String correo) {
        for (Usuario u : lista) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                return true;
            }
        }
        return false;
    }

    public static void agregar(Usuario usuario) {
        lista.add(usuario);
    }

    public static Usuario iniciarSesion(String correo, String clave) {
        for (Usuario u : lista) {
            if (u.getCorreo().equalsIgnoreCase(correo) && u.getClave().equals(clave)) {
                return u;
            }
        }
        return null;
    }
}