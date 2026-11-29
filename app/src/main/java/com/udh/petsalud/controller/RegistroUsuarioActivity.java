package com.udh.petsalud.controller;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasUsuario;
import com.udh.petsalud.model.Usuario;
import com.udh.petsalud.model.UsuarioRepositorio;

public class RegistroUsuarioActivity extends AppCompatActivity {

    private EditText etNombreUsuario, etCorreo, etClave;
    private UsuarioRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_usuario);
        setTitle(R.string.titulo_crear_cuenta);

        repositorio = new UsuarioRepositorio(this);
        etNombreUsuario = findViewById(R.id.etNombreUsuario);
        etCorreo = findViewById(R.id.etCorreoRegistro);
        etClave = findViewById(R.id.etClaveRegistro);
        Button btnCrearCuenta = findViewById(R.id.btnCrearCuenta);

        btnCrearCuenta.setOnClickListener(v -> crearCuenta());
    }

    private void crearCuenta() {
        String nombre = etNombreUsuario.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String clave = etClave.getText().toString();
        boolean hayError = false;

        if (nombre.isEmpty()) {
            etNombreUsuario.setError(getString(R.string.error_campo_vacio));
            hayError = true;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError(getString(R.string.error_correo_invalido));
            hayError = true;
        } else if (repositorio.existeCorreo(correo)) {
            etCorreo.setError(getString(R.string.error_correo_existe));
            hayError = true;
        }
        if (!ReglasUsuario.claveValida(clave)) {
            etClave.setError(getString(R.string.error_clave_corta));
            hayError = true;
        }
        if (hayError) return;

        repositorio.agregar(new Usuario(nombre, correo, clave));
        Toast.makeText(this, R.string.msg_cuenta_creada, Toast.LENGTH_LONG).show();
        finish();
    }
}