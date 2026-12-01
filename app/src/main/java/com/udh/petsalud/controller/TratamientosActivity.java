package com.udh.petsalud.controller;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.model.Tratamiento;
import com.udh.petsalud.model.TratamientoRepositorio;
import com.udh.petsalud.view.TratamientoAdapter;

import java.util.List;

public class TratamientosActivity extends BaseActivity {

    private RecyclerView rvTratamientos;
    private TextView tvVacio;
    private TratamientoRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tratamientos);
        setTitle(R.string.titulo_tratamientos);

        repositorio = new TratamientoRepositorio(this);
        rvTratamientos = findViewById(R.id.rvTratamientos);
        tvVacio = findViewById(R.id.tvTratamientosVacio);
        rvTratamientos.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarTratamientos();
    }

    private void cargarTratamientos() {
        List<Tratamiento> lista = repositorio.listar();
        rvTratamientos.setAdapter(new TratamientoAdapter(lista, this::confirmarEliminar));
        tvVacio.setVisibility(lista.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void confirmarEliminar(Tratamiento t) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_eliminar_tratamiento)
                .setMessage(getString(R.string.confirmar_eliminar_tratamiento, t.getMedicamento()))
                .setPositiveButton(R.string.btn_eliminar, (dialog, which) -> {
                    repositorio.eliminar(t.getId());
                    Recordatorios.cancelar(this, (int) t.getId());
                    Toast.makeText(this, R.string.msg_tratamiento_eliminado, Toast.LENGTH_SHORT).show();
                    cargarTratamientos();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}