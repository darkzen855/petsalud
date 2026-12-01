package com.udh.petsalud.model;

import android.content.Context;

import java.util.List;

public class RegistroSaludRepositorio {

    private final PetSaludDao dao;

    public RegistroSaludRepositorio(Context context) {
        dao = BaseDatos.obtener(context).dao();
    }

    public List<RegistroSalud> listar() {
        return conNombre(dao.listarRegistros());
    }

    public List<RegistroSalud> listarPorMascota(long mascotaId) {
        return conNombre(dao.listarRegistrosPorMascota(mascotaId));
    }

    public void agregar(RegistroSalud registro) {
        dao.agregarRegistro(registro);
    }

    public void eliminar(long id) {
        dao.eliminarRegistro(id);
    }

    private List<RegistroSalud> conNombre(List<RegistroSalud> lista) {
        for (RegistroSalud r : lista) {
            r.setMascota(dao.buscarMascota(r.getMascotaId()).getNombre());
        }
        return lista;
    }
}