package com.udh.petsalud.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.model.RegistroSalud;
import com.udh.petsalud.model.RegistroSaludRepositorio;
import com.udh.petsalud.view.RegistroSaludAdapter;

import java.util.List;

public class RegistrosSaludActivity extends BaseActivity {

    private RecyclerView rvRegistros;
    private TextView tvVacio;
    private RegistroSaludRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registros_salud);
        setTitle(R.string.titulo_registros_salud);

        repositorio = new RegistroSaludRepositorio(this);
        rvRegistros = findViewById(R.id.rvRegistros);
        tvVacio = findViewById(R.id.tvRegistrosVacio);
        rvRegistros.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarRegistros();
    }

    private void cargarRegistros() {
        List<RegistroSalud> lista = repositorio.listar();
        rvRegistros.setAdapter(new RegistroSaludAdapter(lista, this::confirmarEliminar));
        tvVacio.setVisibility(lista.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void confirmarEliminar(RegistroSalud r) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_eliminar_registro)
                .setMessage(getString(R.string.confirmar_eliminar_registro, r.getMascota()))
                .setPositiveButton(R.string.btn_eliminar, (dialog, which) -> {
                    repositorio.eliminar(r.getId());
                    Toast.makeText(this, R.string.msg_registro_eliminado, Toast.LENGTH_SHORT).show();
                    cargarRegistros();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}