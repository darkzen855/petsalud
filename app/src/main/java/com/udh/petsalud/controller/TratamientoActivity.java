package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import com.udh.petsalud.R;
import com.udh.petsalud.model.Mascota;
import com.udh.petsalud.model.MascotaRepositorio;
import com.udh.petsalud.model.Tratamiento;
import com.udh.petsalud.model.TratamientoRepositorio;
import com.udh.petsalud.logica.ReglasRecordatorio;
import com.udh.petsalud.logica.ReglasTratamiento;

import java.util.List;

public class TratamientoActivity extends BaseActivity {

    private EditText etMedicamento, etDosis;
    private Spinner spMascota, spFrecuencia;
    private Switch swRecordatorio;
    private CheckBox cbConAlimento;
    private List<Mascota> mascotas;
    private TratamientoRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tratamiento);
        setTitle(R.string.titulo_tratamiento);

        etMedicamento = findViewById(R.id.etMedicamento);
        etDosis = findViewById(R.id.etDosis);
        spMascota = findViewById(R.id.spMascota);
        spFrecuencia = findViewById(R.id.spFrecuencia);
        swRecordatorio = findViewById(R.id.swRecordatorio);
        cbConAlimento = findViewById(R.id.cbConAlimento);
        Button btnGuardar = findViewById(R.id.btnGuardarTratamiento);

        repositorio = new TratamientoRepositorio(this);
        MascotaRepositorio mascotaRepositorio = new MascotaRepositorio(this);
        mascotas = mascotaRepositorio.listar();

        ArrayAdapter<String> adapterMascotas = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, mascotaRepositorio.obtenerNombres());
        adapterMascotas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMascota.setAdapter(adapterMascotas);

        ArrayAdapter<CharSequence> adapterFrecuencia = ArrayAdapter.createFromResource(
                this, R.array.frecuencias, android.R.layout.simple_spinner_item);
        adapterFrecuencia.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFrecuencia.setAdapter(adapterFrecuencia);

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private boolean estaVacio(EditText campo) {
        if (campo.getText().toString().trim().isEmpty()) {
            campo.setError(getString(R.string.error_campo_vacio));
            return true;
        }
        return false;
    }

    private void guardar() {
        boolean hayError = false;
        if (estaVacio(etMedicamento)) hayError = true;
        if (estaVacio(etDosis)) hayError = true;
        if (mascotas.isEmpty()) {
            Toast.makeText(this, R.string.error_sin_mascotas, Toast.LENGTH_SHORT).show();
            hayError = true;
        }
        if (hayError) return;

        Mascota mascota = mascotas.get(spMascota.getSelectedItemPosition());

        String medicamento = etMedicamento.getText().toString().trim();
        if (ReglasTratamiento.medicamentoRepetido(medicamento,
                repositorio.listarMedicamentos(mascota.getId()))) {
            etMedicamento.setError(getString(R.string.error_medicamento_repetido, mascota.getNombre()));
            return;
        }

        Tratamiento tratamiento = new Tratamiento(
                0,
                mascota.getId(),
                mascota.getNombre(),
                etMedicamento.getText().toString().trim(),
                etDosis.getText().toString().trim(),
                spFrecuencia.getSelectedItem().toString(),
                swRecordatorio.isChecked(),
                cbConAlimento.isChecked());

        long id = repositorio.agregar(tratamiento);
        if (tratamiento.isRecordatorio()) {
            Recordatorios.programar(this, (int) id,
                    getString(R.string.notif_dosis_titulo, mascota.getNombre()),
                    getString(R.string.notif_dosis_texto, tratamiento.getMedicamento(), tratamiento.getDosis()),
                    System.currentTimeMillis() + ReglasRecordatorio.UN_MINUTO,
                    ReglasRecordatorio.horas(tratamiento.getFrecuencia()) * ReglasRecordatorio.UNA_HORA);
        }
        Toast.makeText(this, R.string.msg_tratamiento_guardado, Toast.LENGTH_LONG).show();
        finish();
    }
}