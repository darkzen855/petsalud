package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.Historial;
import com.udh.petsalud.model.RegistroSaludRepositorio;
import com.udh.petsalud.model.TratamientoRepositorio;

public class DetalleMascotaActivity extends BaseActivity {

    private String historial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_mascota);
        setTitle(R.string.titulo_detalle);

        Intent intent = getIntent();
        long id = intent.getLongExtra(MascotasActivity.EXTRA_ID, 0);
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

        historial = Historial.generarTexto(nombre,
                new TratamientoRepositorio(this).listarPorMascota(id),
                new RegistroSaludRepositorio(this).listarPorMascota(id));
        ((TextView) findViewById(R.id.tvHistorial)).setText(historial);

        Button btnCompartir = findViewById(R.id.btnCompartir);
        btnCompartir.setOnClickListener(v -> compartir());
    }

    private void compartir() {
        Intent enviar = new Intent(Intent.ACTION_SEND);
        enviar.setType("text/plain");
        enviar.putExtra(Intent.EXTRA_TEXT, historial);
        startActivity(Intent.createChooser(enviar, getString(R.string.titulo_compartir)));
    }
}