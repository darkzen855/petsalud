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
import com.udh.petsalud.model.MascotaRepositorio;
import com.udh.petsalud.model.Tratamiento;
import com.udh.petsalud.model.TratamientoRepositorio;

public class TratamientoActivity extends BaseActivity {

    private EditText etMedicamento, etDosis;
    private Spinner spMascota, spFrecuencia;
    private Switch swRecordatorio;
    private CheckBox cbConAlimento;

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

        // Aquí está el cambio aplicado: new MascotaRepositorio(this).obtenerNombres()
        ArrayAdapter<String> adapterMascotas = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, new MascotaRepositorio(this).obtenerNombres());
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
        if (spMascota.getSelectedItem() == null) {
            Toast.makeText(this, R.string.error_sin_mascotas, Toast.LENGTH_SHORT).show();
            hayError = true;
        }
        if (hayError) return;

        Tratamiento tratamiento = new Tratamiento(
                spMascota.getSelectedItem().toString(),
                etMedicamento.getText().toString().trim(),
                etDosis.getText().toString().trim(),
                spFrecuencia.getSelectedItem().toString(),
                swRecordatorio.isChecked(),
                cbConAlimento.isChecked());

        TratamientoRepositorio.agregar(tratamiento);
        Toast.makeText(this, R.string.msg_tratamiento_guardado, Toast.LENGTH_LONG).show();
        finish();
    }
}