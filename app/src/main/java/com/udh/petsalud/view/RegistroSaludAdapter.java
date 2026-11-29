package com.udh.petsalud.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.petsalud.R;
import com.udh.petsalud.model.RegistroSalud;

import java.util.List;

public class RegistroSaludAdapter extends RecyclerView.Adapter<RegistroSaludAdapter.RegistroViewHolder> {

    public interface OnRegistroLongClickListener {
        void onRegistroLongClick(RegistroSalud registro);
    }

    private final List<RegistroSalud> registros;
    private final OnRegistroLongClickListener listener;

    public RegistroSaludAdapter(List<RegistroSalud> registros, OnRegistroLongClickListener listener) {
        this.registros = registros;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RegistroViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_registro_salud, parent, false);
        return new RegistroViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull RegistroViewHolder holder, int position) {
        final RegistroSalud r = registros.get(position);
        holder.tvTipo.setText(r.getTipo());
        holder.tvMascota.setText(holder.itemView.getContext()
                .getString(R.string.fila_registro_mascota, r.getMascota(), r.getFecha()));
        holder.tvDetalle.setText(r.getDetalle());
        if (r.getProximaFecha().isEmpty()) {
            holder.tvProxima.setVisibility(View.GONE);
        } else {
            holder.tvProxima.setVisibility(View.VISIBLE);
            holder.tvProxima.setText(holder.itemView.getContext()
                    .getString(R.string.fila_registro_proxima, r.getProximaFecha()));
        }
        holder.itemView.setOnLongClickListener(v -> {
            listener.onRegistroLongClick(r);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return registros.size();
    }

    static class RegistroViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTipo;
        final TextView tvMascota;
        final TextView tvDetalle;
        final TextView tvProxima;

        RegistroViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTipo = itemView.findViewById(R.id.tvRegistroTipo);
            tvMascota = itemView.findViewById(R.id.tvRegistroMascota);
            tvDetalle = itemView.findViewById(R.id.tvRegistroDetalle);
            tvProxima = itemView.findViewById(R.id.tvRegistroProxima);
        }
    }
}