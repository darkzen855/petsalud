package com.udh.petsalud.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.petsalud.R;
import com.udh.petsalud.model.Usuario;
import com.udh.petsalud.model.UsuarioRepositorio;

public class LoginActivity extends AppCompatActivity {

    private EditText etCorreo, etClave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        setTitle(R.string.login_titulo);

        etCorreo = findViewById(R.id.etCorreo);
        etClave = findViewById(R.id.etClave);
        Button btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        Button btnIrCrearCuenta = findViewById(R.id.btnIrCrearCuenta);

        btnIniciarSesion.setOnClickListener(v -> iniciarSesion());
        btnIrCrearCuenta.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroUsuarioActivity.class)));
    }

    private void iniciarSesion() {
        String correo = etCorreo.getText().toString().trim();
        String clave = etClave.getText().toString();

        boolean hayError = false;
        if (correo.isEmpty()) {
            etCorreo.setError(getString(R.string.error_campo_vacio));
            hayError = true;
        }
        if (clave.isEmpty()) {
            etClave.setError(getString(R.string.error_campo_vacio));
            hayError = true;
        }
        if (hayError) return;

        Usuario usuario = new UsuarioRepositorio(this).iniciarSesion(correo, clave);
        if (usuario == null) {
            Toast.makeText(this, R.string.error_credenciales, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, getString(R.string.msg_bienvenida, usuario.getNombre()),
                Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, InicioActivity.class));
        finish();
    }
}