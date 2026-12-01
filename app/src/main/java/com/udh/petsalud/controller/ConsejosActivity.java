package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasConsejo;
import com.udh.petsalud.model.Consejo;
import com.udh.petsalud.model.ConsejoRepositorio;

import java.util.List;

public class ConsejosActivity extends BaseActivity {

    private Spinner spEspecie;
    private TextView tvConsejos;
    private ConsejoRepositorio repositorio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consejos);
        setTitle(R.string.titulo_consejos);

        repositorio = new ConsejoRepositorio(this);
        spEspecie = findViewById(R.id.spEspecieConsejo);
        tvConsejos = findViewById(R.id.tvConsejos);
        Button btnVerConsejos = findViewById(R.id.btnVerConsejos);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.especies, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEspecie.setAdapter(adapter);

        btnVerConsejos.setOnClickListener(v -> mostrarConsejos());
    }

    private void mostrarConsejos() {
        String especie = spEspecie.getSelectedItem().toString();
        List<Consejo> consejos = ReglasConsejo.elegir(
                repositorio.listarPorEspecie(especie),
                repositorio.listarPorEspecie("General"));
        tvConsejos.setText(ReglasConsejo.formatear(consejos));
    }
}