package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.Historial;
import com.udh.petsalud.model.RegistroSaludRepositorio;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class InicioActivity extends BaseActivity {

    private TextView tvAgenda;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        tvAgenda = findViewById(R.id.tvAgenda);
        Button btnIrMascotas = findViewById(R.id.btnIrMascotas);
        Button btnIrRegistro = findViewById(R.id.btnIrRegistro);
        Button btnIrTratamiento = findViewById(R.id.btnIrTratamiento);
        Button btnIrTratamientos = findViewById(R.id.btnIrTratamientos);
        Button btnIrRegistroSalud = findViewById(R.id.btnIrRegistroSalud);
        Button btnIrRegistrosSalud = findViewById(R.id.btnIrRegistrosSalud);

        btnIrMascotas.setOnClickListener(v -> startActivity(new Intent(this, MascotasActivity.class)));
        btnIrRegistro.setOnClickListener(v -> startActivity(new Intent(this, RegistroMascotaActivity.class)));
        btnIrTratamiento.setOnClickListener(v -> startActivity(new Intent(this, TratamientoActivity.class)));
        btnIrTratamientos.setOnClickListener(v -> startActivity(new Intent(this, TratamientosActivity.class)));
        btnIrRegistroSalud.setOnClickListener(v -> startActivity(new Intent(this, RegistroSaludActivity.class)));
        btnIrRegistrosSalud.setOnClickListener(v -> startActivity(new Intent(this, RegistrosSaludActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        String hoy = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        tvAgenda.setText(Historial.generarAgenda(new RegistroSaludRepositorio(this).listar(), hoy));
    }
}