package com.udh.petsalud.model;

import android.content.Context;

import java.util.List;

public class TratamientoRepositorio {

    private final PetSaludDao dao;

    public TratamientoRepositorio(Context context) {
        dao = BaseDatos.obtener(context).dao();
    }

    public List<Tratamiento> listar() {
        return conNombre(dao.listarTratamientos());
    }

    public List<Tratamiento> listarPorMascota(long mascotaId) {
        return conNombre(dao.listarTratamientosPorMascota(mascotaId));
    }

    public int contarPorMascota(long mascotaId) {
        return dao.contarTratamientos(mascotaId);
    }

    public List<String> listarMedicamentos(long mascotaId) {
        return dao.listarMedicamentos(mascotaId);
    }

    public long agregar(Tratamiento tratamiento) {
        return dao.agregarTratamiento(tratamiento);
    }

    public void eliminar(long id) {
        dao.eliminarTratamiento(id);
    }

    private List<Tratamiento> conNombre(List<Tratamiento> lista) {
        for (Tratamiento t : lista) {
            t.setMascota(dao.buscarMascota(t.getMascotaId()).getNombre());
        }
        return lista;
    }
}