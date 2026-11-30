package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasMascota;
import com.udh.petsalud.model.Mascota;
import com.udh.petsalud.model.MascotaRepositorio;
import com.udh.petsalud.model.TratamientoRepositorio;
import com.udh.petsalud.view.MascotaAdapter;

import java.util.List;

public class MascotasActivity extends BaseActivity {

    public static final String EXTRA_ID = "extra_id";
    public static final String EXTRA_NOMBRE = "extra_nombre";
    public static final String EXTRA_ESPECIE = "extra_especie";
    public static final String EXTRA_RAZA = "extra_raza";
    public static final String EXTRA_SEXO = "extra_sexo";
    public static final String EXTRA_EDAD = "extra_edad";
    public static final String EXTRA_PESO = "extra_peso";

    private RecyclerView rvMascotas;
    private TextView tvVacio;
    private MascotaRepositorio repositorio;
    private TratamientoRepositorio tratamientoRepositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mascotas);
        setTitle(R.string.titulo_mascotas);

        repositorio = new MascotaRepositorio(this);
        tratamientoRepositorio = new TratamientoRepositorio(this);
        rvMascotas = findViewById(R.id.rvMascotas);
        tvVacio = findViewById(R.id.tvMascotasVacio);
        rvMascotas.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarMascotas();
    }

    private void cargarMascotas() {
        List<Mascota> lista = repositorio.listar();
        rvMascotas.setAdapter(new MascotaAdapter(lista, this::abrirDetalle, this::mostrarOpciones));
        tvVacio.setVisibility(lista.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void abrirDetalle(Mascota m) {
        Intent intent = new Intent(this, DetalleMascotaActivity.class);
        intent.putExtra(EXTRA_ID, m.getId());
        intent.putExtra(EXTRA_NOMBRE, m.getNombre());
        intent.putExtra(EXTRA_ESPECIE, m.getEspecie());
        intent.putExtra(EXTRA_RAZA, m.getRaza());
        intent.putExtra(EXTRA_SEXO, m.getSexo());
        intent.putExtra(EXTRA_EDAD, m.getEdad());
        intent.putExtra(EXTRA_PESO, m.getPesoKg());
        startActivity(intent);
    }

    private void mostrarOpciones(Mascota m) {
        new AlertDialog.Builder(this)
                .setTitle(m.getNombre())
                .setItems(R.array.opciones_mascota, (dialog, which) -> {
                    if (which == 0) {
                        Intent intent = new Intent(this, RegistroMascotaActivity.class);
                        intent.putExtra(RegistroMascotaActivity.EXTRA_ID, m.getId());
                        startActivity(intent);
                    } else {
                        confirmarEliminar(m);
                    }
                })
                .show();
    }

    private void confirmarEliminar(Mascota m) {
        int cantidad = tratamientoRepositorio.contarPorMascota(m.getId());
        if (!ReglasMascota.puedeEliminar(cantidad)) {
            Toast.makeText(this, getString(R.string.error_mascota_con_tratamientos,
                    m.getNombre(), cantidad), Toast.LENGTH_LONG).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_eliminar)
                .setMessage(getString(R.string.msg_confirmar_eliminar, m.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (dialog, which) -> {
                    repositorio.eliminar(m.getId());
                    Toast.makeText(this, R.string.msg_mascota_eliminada, Toast.LENGTH_SHORT).show();
                    cargarMascotas();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}