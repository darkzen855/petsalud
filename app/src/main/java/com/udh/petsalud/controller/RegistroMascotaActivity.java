package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasMascota;
import com.udh.petsalud.model.Mascota;
import com.udh.petsalud.model.MascotaRepositorio;

public class RegistroMascotaActivity extends BaseActivity {

    public static final String EXTRA_ID = "extra_id";

    private EditText etNombre, etRaza, etPeso, etEdad;
    private Spinner spEspecie;
    private RadioGroup rgSexo;
    private MascotaRepositorio repositorio;
    private long idMascota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_mascota);
        setTitle(R.string.titulo_registro);

        repositorio = new MascotaRepositorio(this);
        etNombre = findViewById(R.id.etNombre);
        etRaza = findViewById(R.id.etRaza);
        etPeso = findViewById(R.id.etPeso);
        etEdad = findViewById(R.id.etEdad);
        spEspecie = findViewById(R.id.spEspecie);
        rgSexo = findViewById(R.id.rgSexo);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.especies, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEspecie.setAdapter(adapter);

        idMascota = getIntent().getLongExtra(EXTRA_ID, 0);
        if (idMascota != 0) {
            setTitle(R.string.titulo_editar);
            cargarMascota(adapter);
        }

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private void cargarMascota(ArrayAdapter<CharSequence> adapter) {
        Mascota m = repositorio.buscarPorId(idMascota);
        if (m == null) return;
        etNombre.setText(m.getNombre());
        etRaza.setText(m.getRaza());
        etEdad.setText(m.getEdad());
        etPeso.setText(String.valueOf(m.getPesoKg()));
        spEspecie.setSelection(adapter.getPosition(m.getEspecie()));
        if (m.getSexo().equals(getString(R.string.sexo_macho))) {
            rgSexo.check(R.id.rbMacho);
        } else {
            rgSexo.check(R.id.rbHembra);
        }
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
        if (estaVacio(etEdad)) hayError = true;

        if (rgSexo.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.error_sexo, Toast.LENGTH_SHORT).show();
            hayError = true;
        }
        if (hayError) return;

        double peso;
        try {
            peso = Double.parseDouble(etPeso.getText().toString().trim());
        } catch (NumberFormatException e) {
            etPeso.setError(getString(R.string.error_peso_rango));
            return;
        }

        if (!ReglasMascota.pesoValido(peso)) {
            etPeso.setError(getString(R.string.error_peso_rango));
            return;
        }

        String nombre = etNombre.getText().toString().trim();
        if (ReglasMascota.nombreRepetido(nombre, idMascota, repositorio.listar())) {
            etNombre.setError(getString(R.string.error_nombre_repetido));
            return;
        }

        String sexo = rgSexo.getCheckedRadioButtonId() == R.id.rbMacho
                ? getString(R.string.sexo_macho)
                : getString(R.string.sexo_hembra);

        Mascota mascota = new Mascota(
                idMascota,
                nombre,
                spEspecie.getSelectedItem().toString(),
                etRaza.getText().toString().trim(),
                sexo,
                etEdad.getText().toString().trim(),
                peso);

        if (idMascota == 0) {
            repositorio.agregar(mascota);
            Toast.makeText(this, R.string.msg_mascota_guardada, Toast.LENGTH_SHORT).show();
        } else {
            repositorio.actualizar(mascota);
            Toast.makeText(this, R.string.msg_mascota_actualizada, Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}