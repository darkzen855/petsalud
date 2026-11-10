package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.udh.petsalud.R;

public class DetalleMascotaActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_mascota);
        setTitle(R.string.titulo_detalle);

        Intent intent = getIntent();
        String nombre = intent.getStringExtra(MascotasActivity.EXTRA_NOMBRE);
        String especie = intent.getStringExtra(MascotasActivity.EXTRA_ESPECIE);
        String raza = intent.getStringExtra(MascotasActivity.EXTRA_RAZA);
        String sexo = intent.getStringExtra(MascotasActivity.EXTRA_SEXO);
        String edad = intent.getStringExtra(MascotasActivity.EXTRA_EDAD);
        double peso = intent.getDoubleExtra(MascotasActivity.EXTRA_PESO, 0);

        ((TextView) findViewById(R.id.tvDetalleNombre)).setText(nombre);
        ((TextView) findViewById(R.id.tvDetalleEspecie)).setText(getString(R.string.detalle_especie, especie));
        ((TextView) findViewById(R.id.tvDetalleRaza)).setText(getString(R.string.detalle_raza, raza));
        ((TextView) findViewById(R.id.tvDetalleSexo)).setText(getString(R.string.detalle_sexo, sexo));
        ((TextView) findViewById(R.id.tvDetalleEdad)).setText(getString(R.string.detalle_edad, edad));
        ((TextView) findViewById(R.id.tvDetallePeso)).setText(getString(R.string.detalle_peso, peso));
    }
}