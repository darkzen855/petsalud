package com.udh.petsalud.model;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class MascotaRepositorio {

    private final PetSaludDao dao;

    public MascotaRepositorio(Context context) {
        dao = BaseDatos.obtener(context).dao();
    }

    public List<Mascota> listar() {
        return dao.listarMascotas();
    }

    public Mascota buscarPorId(long id) {
        return dao.buscarMascota(id);
    }

    public List<String> obtenerNombres() {
        List<String> nombres = new ArrayList<>();
        for (Mascota m : listar()) {
            nombres.add(m.getNombre());
        }
        return nombres;
    }

    public void agregar(Mascota mascota) {
        dao.agregarMascota(mascota);
    }

    public void actualizar(Mascota mascota) {
        dao.actualizarMascota(mascota);
    }

    public void eliminar(long id) {
        dao.eliminarMascota(id);
    }
}