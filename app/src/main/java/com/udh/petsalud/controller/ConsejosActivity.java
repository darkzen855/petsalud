package com.udh.petsalud.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.udh.petsalud.R;
import com.udh.petsalud.logica.ReglasConsejo;
import com.udh.petsalud.model.Consejo;
import com.udh.petsalud.model.ConsejoRepositorio;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ConsejosActivity extends BaseActivity {

    private static final String URL =
            "https://raw.githubusercontent.com/darkzen855/petsalud/main/base_de_datos/consejos.json";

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
        descargarConsejos();
    }

    private void descargarConsejos() {
        JsonArrayRequest pedido = new JsonArrayRequest(Request.Method.GET, URL, null,
                respuesta -> {
                    List<Consejo> lista = new ArrayList<>();
                    for (int i = 0; i < respuesta.length(); i++) {
                        JSONObject o = respuesta.optJSONObject(i);
                        lista.add(new Consejo(0, o.optString("especie"), o.optString("texto")));
                    }
                    repositorio.reemplazar(lista);
                },
                error -> Toast.makeText(this, R.string.msg_sin_conexion, Toast.LENGTH_SHORT).show());
        pedido.setRetryPolicy(new DefaultRetryPolicy(10000, 0, 1));
        Volley.newRequestQueue(this).add(pedido);
    }

    private void mostrarConsejos() {
        String especie = spEspecie.getSelectedItem().toString();
        List<Consejo> consejos = ReglasConsejo.elegir(
                repositorio.listarPorEspecie(especie),
                repositorio.listarPorEspecie("General"));
        tvConsejos.setText(ReglasConsejo.formatear(consejos));
    }
}