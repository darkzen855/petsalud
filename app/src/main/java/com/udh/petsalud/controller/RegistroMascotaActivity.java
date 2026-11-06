package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.udh.petsalud.R;

public class RegistroMascotaActivity extends BaseActivity {

    private EditText etNombre, etRaza, etPeso;
    private Spinner spEspecie;
    private RadioGroup rgSexo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_mascota);
        setTitle(R.string.titulo_registro);

        etNombre = findViewById(R.id.etNombre);
        etRaza = findViewById(R.id.etRaza);
        etPeso = findViewById(R.id.etPeso);
        spEspecie = findViewById(R.id.spEspecie);
        rgSexo = findViewById(R.id.rgSexo);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.especies, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEspecie.setAdapter(adapter);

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
        if (estaVacio(etNombre)) hayError = true;
        if (estaVacio(etRaza)) hayError = true;
        if (estaVacio(etPeso)) hayError = true;
        if (rgSexo.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_sexo, Toast.LENGTH_SHORT).show();
            hayError = true;
        }
        if (hayError) return;

        Toast.makeText(this, R.string.msg_mascota_guardada, Toast.LENGTH_LONG).show();
        finish();
    }
}