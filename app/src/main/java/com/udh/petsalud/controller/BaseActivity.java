package com.udh.petsalud.controller;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.petsalud.R;

public abstract class BaseActivity extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_mascotas) {
            startActivity(new Intent(this, MascotasActivity.class));
            return true;
        } else if (id == R.id.action_nueva_mascota) {
            startActivity(new Intent(this, RegistroMascotaActivity.class));
            return true;
        } else if (id == R.id.action_tratamientos) {
            startActivity(new Intent(this, TratamientosActivity.class));
            return true;
        } else if (id == R.id.action_tratamiento) {
            startActivity(new Intent(this, TratamientoActivity.class));
            return true;
        } else if (id == R.id.action_registro_salud) {
            startActivity(new Intent(this, RegistroSaludActivity.class));
            return true;
        } else if (id == R.id.action_registros_salud) {
            startActivity(new Intent(this, RegistrosSaludActivity.class));
            return true;
        } else if (id == R.id.action_cerrar_sesion) {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}