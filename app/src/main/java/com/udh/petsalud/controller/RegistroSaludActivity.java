package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasRecordatorio;
import com.udh.petsalud.logica.ReglasSalud;
import com.udh.petsalud.model.Mascota;
import com.udh.petsalud.model.MascotaRepositorio;
import com.udh.petsalud.model.RegistroSalud;
import com.udh.petsalud.model.RegistroSaludRepositorio;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class RegistroSaludActivity extends BaseActivity {

    private Spinner spMascota, spTipo;
    private EditText etFecha, etDetalle, etProxima;
    private List<Mascota> mascotas;
    private RegistroSaludRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_salud);
        setTitle(R.string.titulo_registro_salud);

        spMascota = findViewById(R.id.spMascotaSalud);
        spTipo = findViewById(R.id.spTipo);
        etFecha = findViewById(R.id.etFecha);
        etDetalle = findViewById(R.id.etDetalle);
        etProxima = findViewById(R.id.etProxima);
        Button btnGuardar = findViewById(R.id.btnGuardarRegistro);

        repositorio = new RegistroSaludRepositorio(this);
        MascotaRepositorio mascotaRepositorio = new MascotaRepositorio(this);
        mascotas = mascotaRepositorio.listar();

        ArrayAdapter<String> adapterMascotas = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, mascotaRepositorio.obtenerNombres());
        adapterMascotas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMascota.setAdapter(adapterMascotas);

        ArrayAdapter<CharSequence> adapterTipos = ArrayAdapter.createFromResource(
                this, R.array.tipos_salud, android.R.layout.simple_spinner_item);
        adapterTipos.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spTipo.setAdapter(adapterTipos);

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private void guardar() {
        if (mascotas.isEmpty()) {
            Toast.makeText(this, R.string.error_sin_mascotas, Toast.LENGTH_SHORT).show();
            return;
        }

        String fecha = etFecha.getText().toString().trim();
        String detalle = etDetalle.getText().toString().trim();
        String proxima = etProxima.getText().toString().trim();

        boolean hayError = false;
        if (!ReglasSalud.fechaValida(fecha)) {
            etFecha.setError(getString(R.string.error_fecha));
            hayError = true;
        }
        if (detalle.isEmpty()) {
            etDetalle.setError(getString(R.string.error_campo_vacio));
            hayError = true;
        }
        if (!proxima.isEmpty() && !ReglasSalud.proximaPosterior(fecha, proxima)) {
            etProxima.setError(getString(R.string.error_proxima));
            hayError = true;
        }
        if (hayError) return;

        Mascota mascota = mascotas.get(spMascota.getSelectedItemPosition());
        String tipo = spTipo.getSelectedItem().toString();
        repositorio.agregar(new RegistroSalud(0, mascota.getId(), mascota.getNombre(),
                tipo, fecha, detalle, proxima));

        String hoy = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        if (!proxima.isEmpty() && ReglasSalud.esPendiente(proxima, hoy)) {
            Recordatorios.programar(this, (int) (System.currentTimeMillis() / 1000),
                    getString(R.string.notif_evento_titulo, tipo),
                    getString(R.string.notif_evento_texto, mascota.getNombre(), tipo, proxima),
                    ReglasRecordatorio.avisoDeFecha(proxima, System.currentTimeMillis()), 0);
        }

        Toast.makeText(this, R.string.msg_registro_guardado, Toast.LENGTH_SHORT).show();
        finish();
    }
}