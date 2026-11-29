package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.udh.petsalud.R;

public class InicioActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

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
}