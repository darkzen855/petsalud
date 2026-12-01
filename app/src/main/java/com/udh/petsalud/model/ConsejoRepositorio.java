package com.udh.petsalud.model;

import android.content.Context;

import java.util.List;

public class ConsejoRepositorio {

    private final PetSaludDao dao;

    public ConsejoRepositorio(Context context) {
        dao = BaseDatos.obtener(context).dao();
    }

    public List<Consejo> listarPorEspecie(String especie) {
        return dao.listarConsejos(especie);
    }

    public void reemplazar(List<Consejo> consejos) {
        dao.borrarConsejos();
        dao.agregarConsejos(consejos);
    }
}